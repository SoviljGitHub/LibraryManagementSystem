package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database.DBConnection;
import model.Autor;
import model.Knjiga;

public class KnjigaDAO {

    public void dodajKnjigu(Knjiga knjiga) throws SQLException {

        String sql = "INSERT INTO Knjiga " +
                     "(naziv, autor_id, brojPrimeraka, opis, godinaStampe, kategorija) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        Connection connection = DBConnection.getConnection();

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setString(1, knjiga.getNaziv());
        ps.setInt(2, knjiga.getAutor().getId());
        ps.setInt(3, knjiga.getBrojPrimeraka());
        ps.setString(4, knjiga.getOpis());
        ps.setInt(5, knjiga.getGodinaStampe());
        ps.setString(6, knjiga.getKategorija());

        ps.executeUpdate();

        ps.close();
        connection.close();
    }


    public List<Knjiga> pronadjiSveKnjige() throws SQLException {

        String sql = "SELECT k.id, k.naziv, k.brojPrimeraka, k.opis, " +
                     "k.godinaStampe, k.kategorija, " +
                     "a.id AS autor_id, a.ime, a.prezime " +
                     "FROM Knjiga k " +
                     "JOIN Autor a ON k.autor_id = a.id";

        Connection connection = DBConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        List<Knjiga> knjige = new ArrayList<>();

        while (rs.next()) {

            Autor autor = new Autor(
                rs.getInt("autor_id"),
                rs.getString("ime"),
                rs.getString("prezime"),
                null
            );

            Knjiga knjiga = new Knjiga(
                rs.getInt("id"),
                rs.getString("naziv"),
                autor,
                rs.getInt("brojPrimeraka"),
                rs.getString("opis"),
                rs.getInt("godinaStampe"),
                rs.getString("kategorija")
            );

            knjige.add(knjiga);
        }

        rs.close();
        ps.close();
        connection.close();

        return knjige;
    }


    public void izmeniKnjigu(Knjiga knjiga) throws SQLException {

        String sql = "UPDATE Knjiga SET " +
                     "naziv = ?, " +
                     "autor_id = ?, " +
                     "brojPrimeraka = ?, " +
                     "opis = ?, " +
                     "godinaStampe = ?, " +
                     "kategorija = ? " +
                     "WHERE id = ?";

        Connection connection = DBConnection.getConnection();

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setString(1, knjiga.getNaziv());
        ps.setInt(2, knjiga.getAutor().getId());
        ps.setInt(3, knjiga.getBrojPrimeraka());
        ps.setString(4, knjiga.getOpis());
        ps.setInt(5, knjiga.getGodinaStampe());
        ps.setString(6, knjiga.getKategorija());
        ps.setInt(7, knjiga.getId());

        ps.executeUpdate();

        ps.close();
        connection.close();
    }


    public void obrisiKnjigu(int id) throws SQLException {

        String sql = "DELETE FROM Knjiga WHERE id = ?";

        Connection connection = DBConnection.getConnection();

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();

        ps.close();
        connection.close();
    }
    
    public List<Knjiga> pretraziPoNazivu(String naziv) throws SQLException {

        String sql = "SELECT " +
                "k.id, k.naziv, k.brojPrimeraka, k.opis, " +
                "k.godinaStampe, k.kategorija, " +
                "a.id AS autor_id, a.ime AS autor_ime, a.prezime AS autor_prezime " +
                "FROM Knjiga k " +
                "JOIN Autor a ON k.autor_id = a.id " +
                "WHERE k.naziv LIKE ?";

        Connection connection = DBConnection.getConnection();

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setString(1, "%" + naziv + "%");

        ResultSet rs = ps.executeQuery();

        List<Knjiga> knjige = new ArrayList<>();

        while (rs.next()) {

            Autor autor = new Autor(
                    rs.getInt("autor_id"),
                    rs.getString("autor_ime"),
                    rs.getString("autor_prezime"),
                    null
            );

            Knjiga knjiga = new Knjiga(
                    rs.getInt("id"),
                    rs.getString("naziv"),
                    autor,
                    rs.getInt("brojPrimeraka"),
                    rs.getString("opis"),
                    rs.getInt("godinaStampe"),
                    rs.getString("kategorija")
            );

            knjige.add(knjiga);
        }

        rs.close();
        ps.close();
        connection.close();

        return knjige;
    }
    
    public List<Knjiga> filtrirajPoKategoriji(String kategorija) throws SQLException {

        String sql = "SELECT k.id, k.naziv, k.brojPrimeraka, k.opis, " +
                "k.godinaStampe, k.kategorija, " +
                "a.id AS autor_id, a.ime AS autor_ime, a.prezime AS autor_prezime " +
                "FROM Knjiga k " +
                "JOIN Autor a ON k.autor_id = a.id " +
                "WHERE k.kategorija = ?";

        Connection connection = DBConnection.getConnection();

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setString(1, kategorija);

        ResultSet rs = ps.executeQuery();

        List<Knjiga> knjige = new ArrayList<>();

        while (rs.next()) {

            Autor autor = new Autor(
                    rs.getInt("autor_id"),
                    rs.getString("autor_ime"),
                    rs.getString("autor_prezime"),
                    null
            );

            Knjiga knjiga = new Knjiga(
                    rs.getInt("id"),
                    rs.getString("naziv"),
                    autor,
                    rs.getInt("brojPrimeraka"),
                    rs.getString("opis"),
                    rs.getInt("godinaStampe"),
                    rs.getString("kategorija")
            );

            knjige.add(knjiga);
        }

        rs.close();
        ps.close();
        connection.close();

        return knjige;
    }
    
    public List<Knjiga> sortirajPoGodiniStampe() throws SQLException {

        String sql = "SELECT k.id, k.naziv, k.brojPrimeraka, k.opis, " +
                "k.godinaStampe, k.kategorija, " +
                "a.id AS autor_id, a.ime AS autor_ime, a.prezime AS autor_prezime " +
                "FROM Knjiga k " +
                "JOIN Autor a ON k.autor_id = a.id " +
                "ORDER BY k.godinaStampe";

        Connection connection = DBConnection.getConnection();

        PreparedStatement ps = connection.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        List<Knjiga> knjige = new ArrayList<>();

        while (rs.next()) {

            Autor autor = new Autor(
                    rs.getInt("autor_id"),
                    rs.getString("autor_ime"),
                    rs.getString("autor_prezime"),
                    null
            );

            Knjiga knjiga = new Knjiga(
                    rs.getInt("id"),
                    rs.getString("naziv"),
                    autor,
                    rs.getInt("brojPrimeraka"),
                    rs.getString("opis"),
                    rs.getInt("godinaStampe"),
                    rs.getString("kategorija")
            );

            knjige.add(knjiga);
        }

        rs.close();
        ps.close();
        connection.close();

        return knjige;
    }
    
    public boolean postojiKnjiga(int id) throws SQLException {

	    String sql = "SELECT 1 FROM Knjiga WHERE id = ?";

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
    
    public boolean dostupnaKnjiga(int id) throws SQLException {

	    String sql = "SELECT 1 FROM Knjiga k "
	            + "WHERE k.id = ? "
	            + "AND k.brojPrimeraka > ("
	            + "SELECT COUNT(*) FROM Pozajmica p "
	            + "WHERE p.knjiga_id = k.id AND p.datumVracanja IS NULL)";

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