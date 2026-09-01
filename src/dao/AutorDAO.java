package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import database.DBConnection;
import model.Autor;

public class AutorDAO {
	
	public void dodajAutora(Autor autor) throws SQLException {
		
	String sql = "INSERT INTO Autor (ime,prezime) VALUES (?,?)";
	
	Connection connection = DBConnection.getConnection();
	
	PreparedStatement ps = connection.prepareStatement(sql);
	
	ps.setString(1,autor.getIme());
	ps.setString(2,autor.getPrezime());
	
	ps.executeUpdate();
	
	ps.close();
	connection.close();
	
	}
	
	public Autor pronadjiAutora(int id) throws SQLException {

	    String sql = "SELECT id, ime, prezime FROM Autor WHERE id = ?";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setInt(1, id);

	    ResultSet rs = ps.executeQuery();

	    Autor autor = null;

	    if (rs.next()) {

	        autor = new Autor(
	            rs.getInt("id"),
	            rs.getString("ime"),
	            rs.getString("prezime")
	        );
	    }

	    rs.close();
	    ps.close();
	    connection.close();

	    return autor;
	}
	
	public void izmeniAutora(Autor autor) throws SQLException {
		
		String sql = "UPDATE Autor SET ime = ?, prezime = ? WHERE id = ?";
		
		Connection connection = DBConnection.getConnection();
		
		PreparedStatement ps = connection.prepareStatement(sql);
		
		ps.setString(1, autor.getIme());
		ps.setString(2, autor.getPrezime());
		ps.setInt(3, autor.getId());
		
		ps.executeUpdate();
		
		ps.close();
		connection.close();
	}
	
	public void obrisiAutora(int id) throws SQLException {
		
		String sql = "DELETE FROM Autor WHERE id = ?";
		
		Connection connection = DBConnection.getConnection();
		
		PreparedStatement ps = connection.prepareStatement(sql);
		
		ps.setInt(1, id);
		
		ps.executeUpdate();
		
		ps.close();
		connection.close();
	}
	
	public boolean postojiAutor(int id) throws SQLException {

	    String sql = "SELECT 1 FROM Autor WHERE id = ?";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setInt(1, id);

	    ResultSet rs = ps.executeQuery();

	    boolean postoji = rs.next();

	    rs.close();
	    ps.close();
	    connection.close();

	    return postoji;
	}
	
	
	
	
}
