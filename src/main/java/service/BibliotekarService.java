package service;

import java.sql.SQLException;

import dao.BibliotekarDAO;
import model.Bibliotekar;

public class BibliotekarService {

private BibliotekarDAO bibliotekarDAO;
	
	public BibliotekarService() {
		
		bibliotekarDAO = new BibliotekarDAO();
		
	}
	
	public void registracijaBibliotekara(Bibliotekar bibliotekar) throws SQLException {
		
		String ime = bibliotekar.getIme();		
		String prezime = bibliotekar.getPrezime();	
		String email = bibliotekar.getEmail();
		String username = bibliotekar.getUsername();
		String lozinka = bibliotekar.getLozinka();
		
		if(ime.isBlank() || prezime.isBlank()) {
			throw new IllegalArgumentException("Ime i prezime ne smeju biti prazni!");
		}
		
		if(!email.contains("@")) {
			throw new IllegalArgumentException("Email mora da sadrzi @.");
		}
		
		if(username.length() < 8) {
			throw new IllegalArgumentException("Username mora da sadrzi vise od 8 karaktera.");
		}
		
		if(!username.matches(".*[A-Z].*")) {
			throw new IllegalArgumentException("Username mora imati bar jedno veliko slovo.");
		}
		
		if(!username.matches(".*[0-9].*")) {
			throw new IllegalArgumentException("Username mora imati bar jedan broj.");
		}
		
		 if (lozinka.length() < 8) {
		        throw new IllegalArgumentException("Lozinka mora imati najmanje 8 karaktera.");
		    }

		    bibliotekarDAO.registracijaBibliotekara(bibliotekar);
	}
	
	public Bibliotekar loginBibliotekara(String username, String lozinka) throws SQLException {

	    if (username == null || username.isBlank()) {
	        throw new IllegalArgumentException("Username ne postoji!");
	    }

	    if (lozinka == null || lozinka.isBlank()) {
	        throw new IllegalArgumentException("Lozinka ne postoji!");
	    }

	    Bibliotekar bibliotekar = bibliotekarDAO.loginBibliotekara(username, lozinka);

	    if (bibliotekar == null) {
	        throw new IllegalArgumentException("Pogresan username ili lozinka!");
	    }

	    return bibliotekar;
	}
}
