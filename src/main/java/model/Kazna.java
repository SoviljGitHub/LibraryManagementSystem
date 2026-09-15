package model;

import java.time.LocalDate;

public class Kazna {

	private int id;
	private Clan clan;
	private LocalDate datumPocetka;
	private LocalDate datumIsteka;
	private String razlog;

	public Kazna(int id, Clan clan, LocalDate datumPocetka,
			LocalDate datumIsteka, String razlog) {

		this.id = id;
		this.clan = clan;
		this.datumPocetka = datumPocetka;
		this.datumIsteka = datumIsteka;
		this.razlog = razlog;
	}

	public Kazna(int id, LocalDate datumPocetka, LocalDate datumIsteka, String razlog, Clan clan) {
		this.id = id;
		this.datumPocetka = datumPocetka;
		this.datumIsteka = datumIsteka;
		this.razlog = razlog;
		this.clan = clan;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Clan getClan() {
		return clan;
	}

	public void setClan(Clan clan) {
		this.clan = clan;
	}

	public LocalDate getDatumPocetka() {
		return datumPocetka;
	}

	public void setDatumPocetka(LocalDate datumPocetka) {
		this.datumPocetka = datumPocetka;
	}

	public LocalDate getDatumIsteka() {
		return datumIsteka;
	}

	public void setDatumIsteka(LocalDate datumIsteka) {
		this.datumIsteka = datumIsteka;
	}

	public String getRazlog() {
		return razlog;
	}

	public void setRazlog(String razlog) {
		this.razlog = razlog;
	}

	@Override
	public String toString() {
		return "Kazna{" +
				"id=" + id +
				", clan=" + clan +
				", datumPocetka=" + datumPocetka +
				", datumIsteka=" + datumIsteka +
				", razlog='" + razlog + '\'' +
				'}';
	}
}