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

	public Kazna(int int1, LocalDate localDate, LocalDate localDate2, String string, Clan clan2) {
		// TODO Auto-generated constructor stub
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