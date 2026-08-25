package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import database.DBConnection;
import model.Clan;

public class ClanDAO {
	
	public void dodajClana(Clan clan) throws SQLException {
		
		String sql = "INSERT INTO CLAN (brojClanskeKarte, ime, prezime, telefon, adresa) VALUES (?,?,?,?,?)";
		
		Connection connection = DBConnection.getConnection();
		
		PreparedStatement ps = connection.prepareStatement(sql);
		
		ps.setString(1,clan.getBrojClanskeKarte());
		ps.setString(2, clan.getIme());
		ps.setString(3, clan.getPrezime());
		ps.setString(4, clan.getTelefon());
		ps.setString(5, clan.getAdresa());
		
		ps.executeUpdate();
		
		ps.close();
		connection.close();
	
	}
	
	public Clan prikaziClana(String brojClanskeKarte) throws SQLException {
		
		String sql = "SELECT brojClanskeKarte, ime, prezime, telefon, adresa FROM Clan WHERE brojClanskeKarte = ?";
		
		Connection connection = DBConnection.getConnection();
		
		PreparedStatement ps = connection.prepareStatement(sql);
		
		ps.setString(1,brojClanskeKarte);
		
		ResultSet rs = ps.executeQuery();
		
		Clan clan = null;
		
		if(rs.next()) {
			
			clan = new Clan (
					
					rs.getString("brojClanskeKarte"),
					rs.getString("ime"),
					rs.getString("prezime"),
					rs.getString("telefon"),
					rs.getString("adresa")
					);
		}
		
		ps.close();
		rs.close();
		connection.close();
		
		return clan;
		
	}
	
	public void izmeniClana(Clan clan) throws SQLException {

	    String sql = "UPDATE Clan SET " +
	                 "brojClanskeKarte = ?, " +
	                 "ime = ?, " +
	                 "prezime = ?, " +
	                 "telefon = ?, " +
	                 "adresa = ? " +
	                 "WHERE id = ?";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setString(1, clan.getBrojClanskeKarte());
	    ps.setString(2, clan.getIme());
	    ps.setString(3, clan.getPrezime());
	    ps.setString(4, clan.getTelefon());
	    ps.setString(5, clan.getAdresa());
	    ps.setInt(6, clan.getId());

	    ps.executeUpdate();

	    ps.close();
	    connection.close();
	}
	
	public void obrisiClana(int id) throws SQLException {

	    String sql = "DELETE FROM Clan WHERE id = ?";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setInt(1, id);

	    ps.executeUpdate();

	    ps.close();
	    connection.close();
	}

}
