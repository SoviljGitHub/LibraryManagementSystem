package model;

public class Autor {
	
	private int id;
	private String ime;
	private String prezime;
	private String slika;
	
	public Autor(int id, String ime, String prezime, String slika) {

	    this.id = id;
	    this.ime = ime;
	    this.prezime = prezime;
	    this.slika = slika;
	}
	
	public Autor(String ime, String prezime) {
		this.ime = ime;
		this.prezime = prezime;
	}
	
	public Autor(String ime, String prezime, String slika) {
		this.ime = ime;
		this.prezime = prezime;
		this.slika = slika;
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
	
	public String getSlika() {
		return slika;
	}
	
	public void setSlika(String slika) {
		this.slika = slika;
	}
	
	@Override
	public String toString() {
	    return "Autor{" +
	            "id=" + id +
	            ", ime='" + ime + '\'' +
	            ", prezime='" + prezime + '\'' +
	            ", slika='" + slika + '\'' +
	            '}';
	}
	

}
