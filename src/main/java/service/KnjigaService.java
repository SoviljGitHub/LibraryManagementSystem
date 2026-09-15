package service;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import model.Knjiga;
import model.Pozajmica;
import dao.KnjigaDAO;
import dao.PozajmicaDAO;
import model.Autor;
import dao.AutorDAO;

public class KnjigaService {

	private KnjigaDAO knjigaDAO;
	private AutorDAO autorDAO;
	private PozajmicaDAO pozajmicaDAO;
	
	public KnjigaService( ) {
		
		knjigaDAO = new KnjigaDAO();
		autorDAO = new AutorDAO();
		pozajmicaDAO = new PozajmicaDAO();
	}
	
	public void dodajKnjigu(Knjiga knjiga) throws SQLException {

	    if (knjiga == null) {
	        throw new IllegalArgumentException(
	                "Knjiga ne postoji."
	        );
	    }

	    String naziv = knjiga.getNaziv();
	    int brojPrimeraka = knjiga.getBrojPrimeraka();
	    String opis = knjiga.getOpis();
	    int godinaStampe = knjiga.getGodinaStampe();
	    String kategorija = knjiga.getKategorija();


	    if (naziv == null || naziv.isBlank()
	            || opis == null || opis.isBlank()
	            || kategorija == null || kategorija.isBlank()) {

	        throw new IllegalArgumentException(
	                "Ne sme biti prazno polje."
	        );
	    }


	    if (knjiga.getAutor() == null) {

	        throw new IllegalArgumentException(
	                "Autor nije izabran."
	        );
	    }

	    int autor_id = knjiga.getAutor().getId();
	    
	    if (brojPrimeraka <= 0) {

	        throw new IllegalArgumentException(
	                "Mora biti vise primeraka od 0."
	        );
	    }


	    int trenutnaGodina = LocalDate.now().getYear();

	    if (godinaStampe > trenutnaGodina) {

	        throw new IllegalArgumentException(
	                "Godina stampe ne moze biti u buducnosti."
	        );
	    }


	    List<Autor> autor = autorDAO.pronadjiSveAutore();

	    if (autor == null) {

	        throw new IllegalArgumentException(
	                "Autor ne postoji."
	        );
	    }


	    knjigaDAO.dodajKnjigu(knjiga);
	}
	
	public List<Knjiga> pronadjiSveKnjige() throws SQLException {
		
		List<Knjiga> knjiga = knjigaDAO.pronadjiSveKnjige();
		
		if(knjiga == null) {
			 throw new IllegalArgumentException(
		                "Knjiga ne postoji."
		        );
		}
		
		return knjiga;
	
		
	}
	
	public void izmeniKnjigu(Knjiga knjiga) throws SQLException {
		
		if(knjiga == null) {
			throw new IllegalArgumentException(
	                "Knjiga ne postoji."
	        );
		}
		
		String naziv = knjiga.getNaziv();
		
		if(naziv == null || naziv.isBlank()) {
			throw new IllegalArgumentException(
	                "Naziv ne sme biti prazan."
	        );
		}
		
		int brojPrimeraka = knjiga.getBrojPrimeraka();
		
		if(brojPrimeraka <= 0) {
			throw new IllegalArgumentException(
	                "Broj primeraka ne sme biti negativan."
	        );
		}
		
		int danas = LocalDate.now().getYear();
		int godinaStampe = knjiga.getGodinaStampe();
		
		if(godinaStampe > danas) {
			throw new IllegalArgumentException(
	                "Godina stampe ne sme biti veca od sadasnje."
	        );
		}
		
		int autor_id = knjiga.getAutor().getId();
		boolean autor = autorDAO.postojiAutor(autor_id);
		
		if(!autor) {
			throw new IllegalArgumentException(
	                "Autor ne postoji!"
	        );
		}
		
		int id = knjiga.getId();
		
		int brojAktivnihPozajmica = pozajmicaDAO.brojAktivnihPozajmicaZaKnjigu(id);
		
		if(brojAktivnihPozajmica > brojPrimeraka) {
			throw new IllegalArgumentException(
	                "Broj aktivnih pozajmica ne moze da bude veci od broja primeraka."
	        );
			
		}
		
		knjigaDAO.izmeniKnjigu(knjiga);
		
	}

}
