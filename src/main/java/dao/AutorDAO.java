package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database.DBConnection;
import model.Autor;


public class AutorDAO {
	
	public void dodajAutora(Autor autor) throws SQLException {
		
	String sql = "INSERT INTO Autor (ime,prezime,slika) VALUES (?,?,?)";
	
	Connection connection = DBConnection.getConnection();
	
	PreparedStatement ps = connection.prepareStatement(sql);
	
	ps.setString(1,autor.getIme());
	ps.setString(2,autor.getPrezime());
	ps.setString(3,autor.getSlika());
	
	ps.executeUpdate();
	
	ps.close();
	connection.close();
	
	}
	
	public List<Autor> pronadjiSveAutore() throws SQLException{
		
		String sql = "SELECT id, ime, prezime, slika FROM Autor";
		
		Connection connection = DBConnection.getConnection();
		
		PreparedStatement ps = connection.prepareStatement(sql);
		
		ResultSet rs = ps.executeQuery();
		
		List<Autor> autori = new ArrayList<>();
		
		while(rs.next()) {
            Autor autor = new Autor(
            		  rs.getInt(1),
                    rs.getString("ime"),
                    rs.getString("prezime"),
                    rs.getString("slika")
            );
            
            autori.add(autor);

		}
		
        rs.close();
        ps.close();
        connection.close();

        return autori;
		
	}
	
	public void izmeniAutora(Autor autor) throws SQLException {

	    String sql = "UPDATE Autor SET ime = ?, prezime = ?, slika = ? WHERE id = ?";

	    Connection connection = DBConnection.getConnection();

	    PreparedStatement ps = connection.prepareStatement(sql);

	    ps.setString(1, autor.getIme());
	    ps.setString(2, autor.getPrezime());
	    ps.setString(3, autor.getSlika());
	    ps.setInt(4, autor.getId());

	    int brojIzmenjenih = ps.executeUpdate();

	    System.out.println("Izmenjeni redovi: " + brojIzmenjenih);
	    System.out.println("ID autora: " + autor.getId());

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
