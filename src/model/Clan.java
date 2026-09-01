package model;

public class Clan {

	private int id;
	private String brojClanskeKarte;
	private String ime;
	private String prezime;
	private String telefon;
	private String adresa;
	private String email;

	public Clan(int id, String brojClanskeKarte, String ime, String prezime,
			String telefon, String adresa, String email) {

		this.id = id;
		this.brojClanskeKarte = brojClanskeKarte;
		this.ime = ime;
		this.prezime = prezime;
		this.telefon = telefon;
		this.adresa = adresa;
		this.email = email;
	}

	public Clan(String brojClanskeKarte, String ime, String prezime, String telefon, String adresa, String email) {
		this.brojClanskeKarte = brojClanskeKarte;
		this.ime = ime;
		this.prezime = prezime;
		this.telefon = telefon;
		this.adresa = adresa;
		this.email = email;
	}

	public Clan(String ime, String prezime) {
		this.ime = ime;
		this.prezime = prezime;
	}

	public Clan(String brojClanskeKarte, String ime, String prezime) {
		this.brojClanskeKarte = brojClanskeKarte;
		this.ime = ime;
		this.prezime = prezime;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBrojClanskeKarte() {
		return brojClanskeKarte;
	}

	public void setBrojClanskeKarte(String brojClanskeKarte) {
		this.brojClanskeKarte = brojClanskeKarte;
	}

	public String getIme() {
		return ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getPrezime() {
		return prezime;
	}

	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}

	public String getTelefon() {
		return telefon;
	}

	public void setTelefon(String telefon) {
		this.telefon = telefon;
	}

	public String getAdresa() {
		return adresa;
	}

	public void setAdresa(String adresa) {
		this.adresa = adresa;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Clan{" +
				"id=" + id +
				", brojClanskeKarte='" + brojClanskeKarte + '\'' +
				", ime='" + ime + '\'' +
				", prezime='" + prezime + '\'' +
				", telefon='" + telefon + '\'' +
				", adresa='" + adresa + '\'' +
				", email='" + email + '\'' +
				'}';
	}
}