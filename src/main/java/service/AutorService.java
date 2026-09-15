package service;

import java.sql.SQLException;
import java.util.List;

import dao.AutorDAO;
import model.Autor;

public class AutorService {
	
	private AutorDAO autorDAO;
	
	public AutorService() {
		
		autorDAO = new AutorDAO();
		
	}
	
	public void dodajAutora(Autor autor) throws SQLException {
		
		autorDAO.dodajAutora(autor);
		
	}
	
	public List<Autor> pronadjiSveAutore() throws SQLException {
		
		return autorDAO.pronadjiSveAutore();
		
	}
	
	public void izmeniAutora(Autor autor) throws SQLException {
		
		autorDAO.izmeniAutora(autor);
		
	}
	
	public void obrisiAutora(int id) throws SQLException {
		
		autorDAO.obrisiAutora(id);
		
	}

}
