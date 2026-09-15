package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import database.DBConnection;
import model.Bibliotekar;

public class BibliotekarDAO {
	
	public void registracijaBibliotekara(Bibliotekar bibliotekar) throws SQLException {
		
		String sql = "INSERT INTO Bibliotekar (ime,prezime,email,username,lozinka) VALUES(?,?,?,?,?)";
		
		Connection connection = DBConnection.getConnection();
		
		PreparedStatement ps = connection.prepareStatement(sql);
		
		ps.setString(1,bibliotekar.getIme());
		ps.setString(2,bibliotekar.getPrezime());
		ps.setString(3,bibliotekar.getEmail());
		ps.setString(4,bibliotekar.getUsername());
		ps.setString(5,bibliotekar.getLozinka());
		
		ps.executeUpdate();
		
		ps.close();
		connection.close();
		
	}
	
	 public Bibliotekar loginBibliotekara(String username, String lozinka) throws SQLException {

	        String sql = "SELECT ime, prezime " +
	                     "FROM Bibliotekar " +
	                     "WHERE username = ? AND lozinka = ?";

	        Connection connection = DBConnection.getConnection();

	        PreparedStatement ps = connection.prepareStatement(sql);

	        ps.setString(1, username);
	        ps.setString(2, lozinka);

	        ResultSet rs = ps.executeQuery();

	        Bibliotekar bibliotekar = null;

	        if (rs.next()) {

	            bibliotekar = new Bibliotekar(
	                    rs.getString("ime"),
	                    rs.getString("prezime")
	            );
	        }

	        rs.close();
	        ps.close();
	        connection.close();

	        return bibliotekar;
	    }
}
