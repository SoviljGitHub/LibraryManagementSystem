package service;

import java.sql.SQLException;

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
	
	public Autor pronadjiAutora(int id) throws SQLException {
		
		return autorDAO.pronadjiAutora(id);
		
	}
	
	public void izmeniAutora(Autor autor) throws SQLException {
		
		autorDAO.izmeniAutora(autor);
		
	}
	
	public void obrisiAutora(int id) throws SQLException {
		
		autorDAO.obrisiAutora(id);
		
	}

}
