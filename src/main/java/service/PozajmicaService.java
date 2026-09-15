package service;

import java.sql.SQLException;
import java.time.LocalDate;

import model.Clan;
import model.Kazna;
import model.Knjiga;
import model.Pozajmica;
import dao.ClanDAO;
import dao.KaznaDAO;
import dao.KnjigaDAO;
import dao.PozajmicaDAO;

public class PozajmicaService {
	
	private PozajmicaDAO pozajmicaDAO;
	private ClanDAO clanDAO;
	private KnjigaDAO knjigaDAO;
	private KaznaDAO kaznaDAO;
	
	public PozajmicaService() {
		
		pozajmicaDAO = new PozajmicaDAO();
		clanDAO = new ClanDAO();
		knjigaDAO = new KnjigaDAO();
		kaznaDAO = new KaznaDAO();	
		
	}
	
	public void dodajPozajmicu(Pozajmica pozajmica) throws SQLException {
		
		String brojClanskeKarte = pozajmica.getClan().getBrojClanskeKarte();
		int knjiga_id = pozajmica.getKnjiga().getId();
		int clan_id = pozajmica.getClan().getId();
		
		boolean clanPostoji = clanDAO.postojiBrojClanskeKarte(brojClanskeKarte);
		
		if(!clanPostoji) {
			throw new IllegalArgumentException(
	                "Clan ne postoji."
	        );
		}
		
		boolean knjigaPostoji = knjigaDAO.postojiKnjiga(knjiga_id);
		
		if(!knjigaPostoji) {
			throw new IllegalArgumentException(
	                "Knjiga ne postoji."
	        );
		}
		
		boolean aktivnaKazna = kaznaDAO.imaAktivnuKaznu(clan_id);
		
		if(aktivnaKazna) {
			throw new IllegalArgumentException(
	                "Clan ima aktivnu kaznu."
	        );
		}
		
	    boolean isteklaPozajmica =
	            pozajmicaDAO.imaAktivnuPozajmicuKojojJeIstekaoRok(clan_id);

	    if (isteklaPozajmica) {
	        throw new IllegalArgumentException(
	                "Clan ima aktivnu pozajmicu kojoj je istekao rok."
	        );
	    }
		
		int brojAktivnihPozajmica = pozajmicaDAO.brojAktivnihPozajmicaZaClana(clan_id);
		
		if(brojAktivnihPozajmica >= 3) {
			throw new IllegalArgumentException(
	                "Ne sme da postoji vise od 3 aktivne pozajmice."
	        );
		}
		
		boolean clanImaKnjigu = clanDAO.clanVecImaKnjigu(clan_id, knjiga_id);
		
		if(clanImaKnjigu) {
			throw new IllegalArgumentException(
	                "Clan ima vec istu knjigu."
	        );
		}
		
		boolean dostupnaKnjiga = knjigaDAO.dostupnaKnjiga(knjiga_id);
		
		if(!dostupnaKnjiga) {
			throw new IllegalArgumentException(
	                "Knjiga ne postoji u biblioteci."
	        );
		}
		
		pozajmicaDAO.dodajPozajmicu(pozajmica);
		
	}
	
	public Pozajmica prikaziPozajmicu(int id) throws SQLException {

	    Pozajmica pozajmica = pozajmicaDAO.prikaziPozajmicu(id);

	    if (pozajmica == null) {
	        throw new IllegalArgumentException(
	                "Pozajmica ne postoji!"
	        );
	    }

	    return pozajmica;
	}
	
	public void vratiKnjigu(int pozajmicaId) throws SQLException {

	    Pozajmica pozajmica = pozajmicaDAO.prikaziPozajmicu(pozajmicaId);

	    if (pozajmica == null) {
	        throw new IllegalArgumentException(
	                "Pozajmica ne postoji."
	        );
	    }

	    if (pozajmica.getDatumVracanja() != null) {
	        throw new IllegalArgumentException(
	                "Knjiga je vec vracena."
	        );
	    }

	    LocalDate danas = LocalDate.now();

	    LocalDate rokVracanja =
	            pozajmica.getRokVracanja();

	    // Upisujemo datum stvarnog vracanja
	    pozajmicaDAO.vratiKnjigu(
	            pozajmicaId,
	            danas
	    );

	    // Ako je knjiga vracena nakon roka,
	    // kreira se kazna od 7 dana
	    if (danas.isAfter(rokVracanja)) {

	        Clan clan = pozajmica.getClan();

	        LocalDate datumPocetka = danas;
	        LocalDate datumIsteka = danas.plusDays(7);

	        Kazna kazna = new Kazna(
	                0,
	                clan,
	                datumPocetka,
	                datumIsteka,
	                "Kasnjenje sa vracanjem knjige"
	        );

	        kaznaDAO.dodajKaznu(kazna);
	    }
	}

}
