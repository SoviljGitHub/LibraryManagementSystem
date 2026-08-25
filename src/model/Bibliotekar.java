package model;

public class Bibliotekar {

	private int id;
	private String ime;
	private String prezime;
	private String email;
	private String username;
	private String lozinka;

	public Bibliotekar(int id, String ime, String prezime, String email,
			String username, String lozinka) {

		this.id = id;
		this.ime = ime;
		this.prezime = prezime;
		this.email = email;
		this.username = username;
		this.lozinka = lozinka;
	}

	public Bibliotekar(String ime, String prezime) {
	    this.ime = ime;
	    this.prezime = prezime;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getLozinka() {
		return lozinka;
	}

	public void setLozinka(String lozinka) {
		this.lozinka = lozinka;
	}

	@Override
	public String toString() {
		return "Bibliotekar{" +
				"id=" + id +
				", ime='" + ime + '\'' +
				", prezime='" + prezime + '\'' +
				", email='" + email + '\'' +
				", username='" + username + '\'' +
				", lozinka='" + lozinka + '\'' +
				'}';
	}
}