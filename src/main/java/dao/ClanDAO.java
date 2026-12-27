package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import database.DBConnection;
import model.Clan;

public class ClanDAO {
	
	public void dodajClana(Clan clan) throws SQLException {
		
		String sql = "INSERT INTO CLAN (brojClanskeKarte, ime, prezime, telefon, adresa, email) VALUES (?,?,?,?,?,?)";
		
		Connection connection = DBConnection.getConnection();
		
		PreparedStatement ps = connection.prepareStatement(sql);
		
		ps.setString(1,clan.getBrojClanskeKarte());
		ps.setString(2, clan.getIme());
		ps.setString(3, clan.getPrezime());
		ps.setString(4, clan.getTelefon());
		ps.setString(5, clan.getAdresa());
		ps.setString(6, clan.getEmail());
		
		ps.executeUpdate();
		
		ps.close();
		connection.close();
	
	}
	
	public Clan prikaziClana(String brojClanskeKarte) throws SQLException {
		
		String sql = "SELECT id, brojClanskeKarte, ime, prezime, telefon, adresa, email FROM Clan WHERE brojClanskeKarte = ?";
		
		Connection connection = DBConnection.getConnection();
		
		PreparedStatement ps = connection.prepareStatement(sql);
		
		ps.setString(1,brojClanskeKarte);
		
		ResultSet rs = ps.executeQuery();
		
		Clan clan = null;
		
		if(rs.next()) {
			
			clan = new Clan (
					
					rs.getInt("id"),
					rs.getString("brojClanskeKarte"),
					rs.getString("ime"),
					rs.getString("prezime"),
					rs.getString("telefon"),
					rs.getString("adresa"),
					rs.getString("email")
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
	                 "adresa = ?, " +
	                 "email = ? " +
	                 "WHERE id = ?";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setString(1, clan.getBrojClanskeKarte());
	    ps.setString(2, clan.getIme());
	    ps.setString(3, clan.getPrezime());
	    ps.setString(4, clan.getTelefon());
	    ps.setString(5, clan.getAdresa());
	    ps.setString(6, clan.getEmail());
	    ps.setInt(7, clan.getId());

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
	
	public boolean postojiBrojClanskeKarte(String brojClanskeKarte) throws SQLException {

	    String sql = "SELECT 1 FROM Clan WHERE brojClanskeKarte = ?";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setString(1, brojClanskeKarte);

	    ResultSet rs = ps.executeQuery();

	    boolean postoji = rs.next();

	    rs.close();
	    ps.close();
	    connection.close();

	    return postoji;
	}
	
	public boolean clanVecImaKnjigu(int clanId, int knjigaId) throws SQLException {

	    String sql = "SELECT 1 FROM Pozajmica "
	            + "WHERE clan_id = ? "
	            + "AND knjiga_id = ? "
	            + "AND datumVracanja IS NULL";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setInt(1, clanId);
	    ps.setInt(2, knjigaId);

	    ResultSet rs = ps.executeQuery();

	    boolean postoji = rs.next();

	    rs.close();
	    ps.close();
	    connection.close();

	    return postoji;
	}
	
	public boolean postojiBrojClanskeKarteZaDrugogClana(String brojClanskeKarte, int id) throws SQLException {
		
		String sql = "SELECT 1 FROM Clan WHERE brojClanskeKarte = ? AND id != ?";
		
	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);
	    
	    ps.setString(1, brojClanskeKarte);
	    ps.setInt(2, id);
	    
	    ResultSet rs = ps.executeQuery();
	    
	    boolean postoji = rs.next();
	    
	    rs.close();
	    ps.close();
	    connection.close();
		
		return postoji;
	}

}
