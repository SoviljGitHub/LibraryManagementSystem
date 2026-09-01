package model;

import java.time.LocalDate;

public class Pozajmica {

	private int id;
	private Knjiga knjiga;
	private Clan clan;
	private LocalDate datumPozajmice;
	private LocalDate rokVracanja;
	private LocalDate datumVracanja;

	public Pozajmica(Knjiga knjiga, Clan clan,
			LocalDate datumPozajmice, LocalDate rokVracanja,
			LocalDate datumVracanja) {

		this.knjiga = knjiga;
		this.clan = clan;
		this.datumPozajmice = datumPozajmice;
		this.rokVracanja = rokVracanja;
		this.datumVracanja = datumVracanja;
	}

	public Pozajmica(LocalDate datumPozajmice, LocalDate rokVracanja, LocalDate datumVracanja, Clan clan, Knjiga knjiga) {
		this.datumPozajmice = datumPozajmice;
		this.rokVracanja = rokVracanja;
		this.datumVracanja = datumVracanja;
		this.clan = clan;
		this.knjiga = knjiga;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Knjiga getKnjiga() {
		return knjiga;
	}

	public void setKnjiga(Knjiga knjiga) {
		this.knjiga = knjiga;
	}

	public Clan getClan() {
		return clan;
	}

	public void setClan(Clan clan) {
		this.clan = clan;
	}

	public LocalDate getDatumPozajmice() {
		return datumPozajmice;
	}

	public void setDatumPozajmice(LocalDate datumPozajmice) {
		this.datumPozajmice = datumPozajmice;
	}

	public LocalDate getRokVracanja() {
		return rokVracanja;
	}

	public void setRokVracanja(LocalDate rokVracanja) {
		this.rokVracanja = rokVracanja;
	}

	public LocalDate getDatumVracanja() {
		return datumVracanja;
	}

	public void setDatumVracanja(LocalDate datumVracanja) {
		this.datumVracanja = datumVracanja;
	}

	@Override
	public String toString() {
		return "Pozajmica{" +
				"id=" + id +
				", knjiga=" + knjiga +
				", clan=" + clan +
				", datumPozajmice=" + datumPozajmice +
				", rokVracanja=" + rokVracanja +
				", datumVracanja=" + datumVracanja +
				'}';
	}
}