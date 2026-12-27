package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.sql.Date;

import database.DBConnection;
import model.Pozajmica;
import model.Clan;
import model.Kazna;
import model.Knjiga;

public class PozajmicaDAO {
	
	public void dodajPozajmicu(Pozajmica pozajmica) throws SQLException {

	    String sql = "INSERT INTO Pozajmica " +
	                 "(knjiga_id, clan_id, datumPozajmice, rokVracanja, datumVracanja) " +
	                 "VALUES (?, ?, ?, ?, ?)";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setInt(1, pozajmica.getKnjiga().getId());
	    ps.setInt(2, pozajmica.getClan().getId());
	    ps.setDate(3, Date.valueOf(pozajmica.getDatumPozajmice()));
	    ps.setDate(4, Date.valueOf(pozajmica.getRokVracanja()));

	    if (pozajmica.getDatumVracanja() != null) {
	        ps.setDate(5, Date.valueOf(pozajmica.getDatumVracanja()));
	    } else {
	        ps.setDate(5, null);
	    }

	    ps.executeUpdate();

	    ps.close();
	    connection.close();
	}
	
	public Pozajmica prikaziPozajmicu(int id) throws SQLException {

	    String sql = "SELECT p.datumPozajmice, p.rokVracanja, p.datumVracanja, "
	            + "c.id AS clan_id, c.brojClanskeKarte, c.ime, c.prezime, "
	            + "k.naziv "
	            + "FROM Pozajmica p "
	            + "JOIN Clan c ON c.id = p.clan_id "
	            + "JOIN Knjiga k ON k.id = p.knjiga_id "
	            + "WHERE p.id = ?";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setInt(1, id);

	    ResultSet rs = ps.executeQuery();

	    Pozajmica pozajmica = null;

	    if (rs.next()) {

	        Clan clan = new Clan(
	                rs.getString("brojClanskeKarte"),
	                rs.getString("ime"),
	                rs.getString("prezime")
	        );
	        clan.setId(rs.getInt("clan_id"));

	        Knjiga knjiga = new Knjiga(
	                rs.getString("naziv")
	        );

	        LocalDate datumVracanja = null;

	        if (rs.getDate("datumVracanja") != null) {
	            datumVracanja = rs.getDate("datumVracanja").toLocalDate();
	        }

	        pozajmica = new Pozajmica(
	                rs.getDate("datumPozajmice").toLocalDate(),
	                rs.getDate("rokVracanja").toLocalDate(),
	                datumVracanja,
	                clan,
	                knjiga
	        );
	    }

	    rs.close();
	    ps.close();
	    connection.close();

	    return pozajmica;
	}
	
	
	public void obrisiPozajmicu(int id) throws SQLException {
		
		String sql = "DELETE FROM Pozajmica WHERE id = ?";
		
	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);
	    
	    ps.setInt(1, id);
	    
	    ps.executeUpdate();
	    
	    ps.close();
	    connection.close();
	}
	
	public boolean imaAktivnuPozajmicu(int clanId) throws SQLException {

	    String sql = "SELECT 1 FROM Pozajmica " +
	                 "WHERE clan_id = ? AND datumVracanja IS NULL";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setInt(1, clanId);

	    ResultSet rs = ps.executeQuery();

	    boolean postoji = rs.next();

	    rs.close();
	    ps.close();
	    connection.close();

	    return postoji;
	}
	
	public int brojAktivnihPozajmicaZaKnjigu(int id) throws SQLException {

	    String sql = "SELECT COUNT(id) AS brojAktivnihPozajmica "
	            + "FROM Pozajmica "
	            + "WHERE knjiga_id = ? AND datumVracanja IS NULL";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setInt(1, id);

	    ResultSet rs = ps.executeQuery();

	    int brojAktivnihPozajmica = 0;

	    if (rs.next()) {
	        brojAktivnihPozajmica = rs.getInt("brojAktivnihPozajmica");
	    }

	    rs.close();
	    ps.close();
	    connection.close();

	    return brojAktivnihPozajmica;
	}
	
	public int brojAktivnihPozajmicaZaClana(int clan_id) throws SQLException {

	    String sql = "SELECT COUNT(id) AS brojAktivnihPozajmica "
	            + "FROM Pozajmica "
	            + "WHERE clan_id = ? AND datumVracanja IS NULL";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setInt(1, clan_id);

	    ResultSet rs = ps.executeQuery();

	    int brojAktivnihPozajmica = 0;

	    if (rs.next()) {
	        brojAktivnihPozajmica = rs.getInt("brojAktivnihPozajmica");
	    }

	    rs.close();
	    ps.close();
	    connection.close();

	    return brojAktivnihPozajmica;
	}
	
	public boolean imaAktivnuPozajmicuKojojJeIstekaoRok(int clanId) throws SQLException {

	    String sql = "SELECT 1 FROM Pozajmica "
	            + "WHERE clan_id = ? "
	            + "AND datumVracanja IS NULL "
	            + "AND rokVracanja < ?";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setInt(1, clanId);
	    ps.setDate(2, java.sql.Date.valueOf(LocalDate.now()));

	    ResultSet rs = ps.executeQuery();

	    boolean postoji = rs.next();

	    rs.close();
	    ps.close();
	    connection.close();

	    return postoji;
	}
	
	// Vracanje knjige i kazna (null ako nema kasnjenja) upisuju se u istoj transakciji
	public void vratiKnjigu(int pozajmicaId, LocalDate datumVracanja, Kazna kazna) throws SQLException {

	    String sql = "UPDATE Pozajmica "
	            + "SET datumVracanja = ? "
	            + "WHERE id = ?";

	    try (Connection connection = DBConnection.getConnection()) {

	        connection.setAutoCommit(false);

	        try (PreparedStatement ps = connection.prepareStatement(sql)) {

	            ps.setDate(1, Date.valueOf(datumVracanja));
	            ps.setInt(2, pozajmicaId);

	            ps.executeUpdate();

	            if (kazna != null) {
	                new KaznaDAO().dodajKaznu(connection, kazna);
	            }

	            connection.commit();

	        } catch (SQLException | RuntimeException e) {
	            connection.rollback();
	            throw e;
	        }
	    }
	}

}
