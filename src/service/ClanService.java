package service;


import java.sql.SQLException;

import dao.ClanDAO;
import model.Clan;
import dao.PozajmicaDAO;

public class ClanService {
	
	private ClanDAO clanDAO;
	private PozajmicaDAO pozajmicaDAO;
	
	public ClanService() {
		
		clanDAO = new ClanDAO();
	    pozajmicaDAO = new PozajmicaDAO();
		
	}
	
	public void dodajClana(Clan clan) throws SQLException {
		
		String brojClanskeKarte = clan.getBrojClanskeKarte();
		String ime = clan.getIme();
		String prezime = clan.getPrezime();
		String telefon = clan.getTelefon();
		String adresa = clan.getAdresa();
		String email = clan.getEmail();
		
		if (brojClanskeKarte == null || brojClanskeKarte.isBlank()
		        || ime == null || ime.isBlank()
		        || prezime == null || prezime.isBlank()
		        || telefon == null || telefon.isBlank()
		        || adresa == null || adresa.isBlank()
		        || email == null || email.isBlank()) {

		    throw new IllegalArgumentException("Ne sme biti prazno polje.");
		}
		if(!brojClanskeKarte.matches("[A-Z]{2}-[0-9]{3}")) {
			throw new IllegalArgumentException("Ne ispravan broj clanske karte.");
		}
		
		if (clanDAO.postojiBrojClanskeKarte(brojClanskeKarte)) {
		    throw new IllegalArgumentException(
		        "Clan sa ovim brojem clanske karte vec postoji."
		    );
		}
		
		clanDAO.dodajClana(clan);
		
	}
	
	public Clan prikaziClana(String brojClanskeKarte) throws SQLException {
		
		Clan clan = clanDAO.prikaziClana(brojClanskeKarte);
		
		if(clan == null) {
			throw new IllegalArgumentException("Clana nema u bazi");
		}
		
		return clan;
	}
	
	public void izmeniClana(Clan clan) throws SQLException {

	    if (clan == null) {
	        throw new IllegalArgumentException("Clan ne sme biti null.");
	    }

	    if (clan.getBrojClanskeKarte() == null ||
	        clan.getBrojClanskeKarte().isBlank()) {

	        throw new IllegalArgumentException(
	                "Broj clanske karte ne sme biti prazan."
	        );
	    }

	    if (!clan.getBrojClanskeKarte().matches("[A-Z]{2}-[0-9]{3}")) {
	        throw new IllegalArgumentException(
	                "Neispravan broj clanske karte."
	        );   
	    }
	    
	    if (clanDAO.postojiBrojClanskeKarteZaDrugogClana(
	            clan.getBrojClanskeKarte(), clan.getId())) {

	        throw new IllegalArgumentException(
	                "Drugi clan vec ima ovaj broj clanske karte."
	        );
	    }
	    
		clanDAO.izmeniClana(clan);
		
	}
	
	public void obrisiClana(int id) throws SQLException {

	    if (pozajmicaDAO.imaAktivnuPozajmicu(id)) {
	        throw new IllegalArgumentException(
	                "Ne mozemo obrisati clana. Clan ima aktivnu pozajmicu."
	        );
	    }

	    clanDAO.obrisiClana(id);
	}

}
