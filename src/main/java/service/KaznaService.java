package service;

import dao.KaznaDAO;
import model.Clan;
import model.Kazna;
import model.Pozajmica;
import dao.ClanDAO;

import java.sql.SQLException;
import java.time.LocalDate;

public class KaznaService {
	
	private ClanDAO clanDAO;
	private KaznaDAO kaznaDAO;
	
	public KaznaService() {
		
		clanDAO = new ClanDAO();
		kaznaDAO = new KaznaDAO();
	}
	
	public void dodajKaznu(Kazna kazna, Pozajmica pozajmica) throws SQLException {

	    String brojClanskeKarte = kazna.getClan().getBrojClanskeKarte();

	    LocalDate rokVracanja = pozajmica.getRokVracanja();

	    LocalDate datumVracanja = pozajmica.getDatumVracanja();


	    Clan clan = clanDAO.prikaziClana(brojClanskeKarte);

	    if (clan == null) {

	        throw new IllegalArgumentException("Clan ne postoji!");

	    }


	    if (datumVracanja == null) {

	        throw new IllegalArgumentException(
	                "Kazna ne moze biti kreirana jer knjiga nije vracena."
	        );

	    }


	    if (!datumVracanja.isAfter(rokVracanja)) {

	        throw new IllegalArgumentException(
	                "Kazna ne moze biti kreirana jer knjiga nije vracena sa zakasnjenjem."
	        );

	    }


	    // ID uzimamo iz baze, jer ga prosledjeni clan ne mora imati
	    kazna.setClan(clan);
	    int clanId = clan.getId();


	    if (kaznaDAO.imaAktivnuKaznu(clanId)) {

	        throw new IllegalArgumentException(
	                "Clan vec ima aktivnu kaznu!"
	        );

	    }


	    kazna.setDatumPocetka(datumVracanja);

	    kazna.setDatumIsteka(datumVracanja.plusDays(7));


	    kaznaDAO.dodajKaznu(kazna);
	}
	
	
	public Kazna prikaziKaznu(Kazna kazna) throws SQLException {

	    if (kazna == null) {

	        throw new IllegalArgumentException(
	                "Kazna ne postoji!"
	        );

	    }

	    String brojClanskeKarte = kazna.getClan().getBrojClanskeKarte();

	    Clan clan = clanDAO.prikaziClana(brojClanskeKarte);

	    if (clan == null) {

	        throw new IllegalArgumentException(
	                "Clan ne postoji!"
	        );

	    }

	    LocalDate danas = LocalDate.now();

	    LocalDate datumIsteka = kazna.getDatumIsteka();

	    if (!danas.isBefore(datumIsteka)) {

	        throw new IllegalArgumentException(
	                "Kazna je istekla!"
	        );

	    }

	    return kazna;
	}
	
	

}
