
# Library Management System

Desktop aplikacija za upravljanje bibliotekom, razvijena u Javi i JavaFX-u, sa SQL Server bazom podataka.

## Tehnologije

- Java 21
- JavaFX
- Maven
- Microsoft SQL Server
- JDBC
- Git i GitHub

## Funkcionalnosti

Aplikacija je namenjena upravljanju bibliotekom i obuhvata rad sa:

- Knjigama
- Autorima
- Clanovima biblioteke
- Bibliotekarima
- Pozajmicama
- Kaznama

## Zahtevi za pokretanje

Za pokretanje aplikacije potrebno je:

- Instalirana Java 21 ili odgovarajuca verzija JDK-a.
- Instaliran Maven.
- Microsoft SQL Server.
- Kreirana i podesena baza podataka `LibraryManagmentSystem`.
- Konfigurisana konekcija sa bazom podataka.

## Pokretanje aplikacije

### 1. Preuzimanje projekta

Klonirati repozitorijum:

```bash
git clone https://github.com/SoviljGitHub/LibraryManagementSystem.git
```

Uci u direktorijum projekta:

```bash
cd LibraryManagementSystem
```

### 2. Konfiguracija baze podataka

Aplikacija koristi Microsoft SQL Server i JDBC za povezivanje sa bazom.

Potrebno je podesiti SQL Server i omoguciti TCP/IP konekciju na odgovarajucem portu.

Podrazumevani port koji se koristi u konfiguraciji je `1433`.

Naziv baze podataka:

`LibraryManagmentSystem`

Za povezivanje iz Linux/WSL okruzenja koristi se SQL Server autentifikacija.

Potrebno je kreirati SQL korisnika sa odgovarajucim pravima nad bazom.

### 3. Konfiguracija pristupnih podataka

U Linux/WSL okruzenju postaviti environment variables:

```bash
export DB_USERNAME="your_username"
export DB_PASSWORD="your_password"
```

Zameniti vrednosti stvarnim pristupnim podacima za SQL Server.

Pristupne podatke ne treba unositi direktno u izvorni kod niti ih postavljati na GitHub.

### 4. Pokretanje aplikacije

Proveriti da li su Java i Maven instalirani:

```bash
java -version
mvn -version
```

Izgraditi projekat:

```bash
mvn clean package
```

Nakon uspesne izgradnje, generisani fajlovi nalaze se u direktorijumu `target`.

Za pokretanje JavaFX aplikacije potrebno je koristiti odgovarajucu Maven JavaFX konfiguraciju projekta.

## Windows i WSL

Aplikacija moze da se pokrece iz Windows okruzenja ili Ubuntu-a kroz WSL.

Kada se aplikacija pokrece iz WSL-a, a SQL Server radi na Windows-u, potrebno je koristiti IP adresu Windows hosta dostupnu iz WSL-a.

IP adresa i mrežna konfiguracija mogu se razlikovati na drugim racunarima.

Windows Firewall mora dozvoliti odgovarajucu TCP konekciju do SQL Servera.

## Bezbednost

- Ne postavljati lozinke i pristupne tokene na GitHub.
- Ne cuvati stvarne pristupne podatke u izvornom kodu.
- Koristiti environment variables za lokalnu konfiguraciju.