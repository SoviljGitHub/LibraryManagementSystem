package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import database.DBConnection;
import model.Clan;
import model.Kazna;

public class KaznaDAO {
	
	public void dodajKaznu(Kazna kazna) throws SQLException {

	    try (Connection connection = DBConnection.getConnection()) {
	        dodajKaznu(connection, kazna);
	    }
	}

	// Koristi postojecu konekciju, da bi upis bio deo iste transakcije
	void dodajKaznu(Connection connection, Kazna kazna) throws SQLException {

	    String sql = "INSERT INTO Kazna " +
	                 "(clan_id, datumPocetka, datumIsteka, razlog) " +
	                 "VALUES (?, ?, ?, ?)";

	    try (PreparedStatement ps = connection.prepareStatement(sql)) {

	        ps.setInt(1, kazna.getClan().getId());
	        ps.setDate(2, Date.valueOf(kazna.getDatumPocetka()));
	        ps.setDate(3, Date.valueOf(kazna.getDatumIsteka()));
	        ps.setString(4, kazna.getRazlog());

	        ps.executeUpdate();
	    }
	}
	
	public Kazna prikaziKaznu(int id) throws SQLException {

	    String sql = "SELECT " +
	                 "k.id, k.datumPocetka, k.datumIsteka, k.razlog, " +
	                 "c.ime, c.prezime, c.brojClanskeKarte " +
	                 "FROM Kazna k " +
	                 "JOIN Clan c ON c.id = k.clan_id " +
	                 "WHERE k.id = ?";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setInt(1, id);

	    ResultSet rs = ps.executeQuery();

	    Kazna kazna = null;

	    if (rs.next()) {

	        Clan clan = new Clan(
	                rs.getString("brojClanskeKarte"),
	                rs.getString("ime"),
	                rs.getString("prezime")
	        );

	        kazna = new Kazna(
	                rs.getInt("id"),
	                rs.getDate("datumPocetka").toLocalDate(),
	                rs.getDate("datumIsteka").toLocalDate(),
	                rs.getString("razlog"),
	                clan
	        );
	    }

	    rs.close();
	    ps.close();
	    connection.close();

	    return kazna;
	}
	
	public boolean imaAktivnuKaznu(int clanId) throws SQLException {

	    String sql = "SELECT 1 FROM Kazna " +
	                 "WHERE clan_id = ? " +
	                 "AND datumIsteka > GETDATE()";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setInt(1, clanId);

	    ResultSet rs = ps.executeQuery();

	    boolean kazna = rs.next();

	    rs.close();
	    ps.close();
	    connection.close();

	    return kazna;
	}

}
