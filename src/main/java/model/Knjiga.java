package model;

public class Knjiga {

    private int id;
    private String naziv;
    private Autor autor;
    private int brojPrimeraka;
    private String opis;
    private int godinaStampe;
    private String kategorija;

    public Knjiga(int id, String naziv, Autor autor, int brojPrimeraka,
                  String opis, int godinaStampe, String kategorija) {

        this.id = id;
        this.naziv = naziv;
        this.autor = autor;
        this.brojPrimeraka = brojPrimeraka;
        this.opis = opis;
        this.godinaStampe = godinaStampe;
        this.kategorija = kategorija;
    }
    
    public Knjiga( String naziv, Autor autor, int brojPrimeraka,
            String opis, int godinaStampe, String kategorija) {

  this.naziv = naziv;
  this.autor = autor;
  this.brojPrimeraka = brojPrimeraka;
  this.opis = opis;
  this.godinaStampe = godinaStampe;
  this.kategorija = kategorija;
}

    public Knjiga(String naziv) {
		this.naziv = naziv;
	}

	public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public int getBrojPrimeraka() {
        return brojPrimeraka;
    }

    public void setBrojPrimeraka(int brojPrimeraka) {
        this.brojPrimeraka = brojPrimeraka;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public int getGodinaStampe() {
        return godinaStampe;
    }

    public void setGodinaStampe(int godinaStampe) {
        this.godinaStampe = godinaStampe;
    }

    public String getKategorija() {
        return kategorija;
    }

    public void setKategorija(String kategorija) {
        this.kategorija = kategorija;
    }

    @Override
    public String toString() {
        return "Knjiga{" +
                "id=" + id +
                ", naziv='" + naziv + '\'' +
                ", autor=" + autor +
                ", brojPrimeraka=" + brojPrimeraka +
                ", opis='" + opis + '\'' +
                ", godinaStampe=" + godinaStampe +
                ", kategorija='" + kategorija + '\'' +
                '}';
    }
}