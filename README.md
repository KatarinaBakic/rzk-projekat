# Turistička agencija – mikroservisna aplikacija

Backend aplikacija za online turističku agenciju zasnovana na **mikroservisnoj arhitekturi**. Omogućava registraciju i prijavu korisnika, upravljanje turističkim destinacijama i njihovim kategorijama, kao i označavanje omiljenih destinacija korisnika.

Projekat je urađen u okviru predmeta **Razvoj zasnovan na komponentama (RZK)**, 2024/2025.

## Tehnologije

- **Java 21**, **Spring Boot 3.3.7**
- **Spring Cloud 2023.0.4**: Netflix Eureka, Spring Cloud Gateway, Spring Cloud Config, OpenFeign
- **Spring Data JPA** + **MySQL**
- **Lombok**, Bean Validation
- **Docker** i **Docker Compose**
- **Maven**

## Arhitektura

```
                         ┌──────────────────┐
     Klijent ──────────► │   API Gateway    │ :8765  (Basic Auth)
                         └────────┬─────────┘
                                  │
        ┌───────────────┬─────────┴───────┬──────────────────────┐
        ▼               ▼                 ▼                      ▼
 ┌─────────────┐ ┌──────────────┐ ┌────────────────┐ ┌───────────────────────┐
 │ user-service│ │travel-service│ │favorite-service│ │ online-agency-service │
 │    :8082    │ │    :8083     │ │     :8081      │ │        :8090          │
 └──────┬──────┘ └──────┬───────┘ └───────┬────────┘ └──────────┬────────────┘
        │               │                 │      Feign          │
        │               │◄────────────────┼─────────────────────┤
        │               │                 │◄────────────────────┘
        ▼               ▼                 ▼
 ┌───────────────────────────────────────────┐
 │            MySQL – rzkprojekat            │
 └───────────────────────────────────────────┘

 naming-server (Eureka) :8761  – registar svih servisa
 config-server          :8888  – centralizovana konfiguracija
```

| Modul | Port | Opis |
|---|---|---|
| `naming-server` | 8761 | Eureka server za registraciju i otkrivanje servisa |
| `config-server` | 8888 | Spring Cloud Config server za centralizovanu konfiguraciju |
| `api-gateway` | 8765 | Jedinstvena ulazna tačka, rutiranje i Basic autentifikacija |
| `user-service` | 8082 | Registracija, prijava, pregled i brisanje korisnika |
| `travel-service` | 8083 | Destinacije i kategorije destinacija |
| `favorite-service` | 8081 | Omiljene destinacije korisnika (aktivne / neaktivne) |
| `online-agency-service` | 8090 | Agregacioni servis koji preko OpenFeign-a kombinuje podatke iz `travel-service` i `favorite-service` |

## Model podataka

- **Korisnik**: ime, prezime, email, šifra, adresa, datum rođenja
- **Kategorija**: naziv, opis
- **Destinacija**: naziv, kratak opis, opis, pripada jednoj kategoriji
- **Omiljeno**: veza korisnika i destinacije sa statusom `aktivno` (`1` = aktivno, `-1` = neaktivno)

## API

### user-service (`/auth`)
| Metoda | Putanja | Opis |
|---|---|---|
| POST | `/auth/registracija` | Registracija novog korisnika |
| POST | `/auth/login` | Prijava korisnika (email i šifra) |
| GET | `/auth/svi` | Lista svih korisnika |
| POST | `/auth/obrisiKorisnika/{email}` | Brisanje korisnika i njegovih omiljenih destinacija |

### travel-service
| Metoda | Putanja | Opis |
|---|---|---|
| GET | `/sveDestinacije` | Sve destinacije |
| GET | `/sveKategorijeDestinacije` | Sve kategorije |
| GET | `/prikaziDestinaciju/{idDestinacije}` | Destinacija po id-ju |
| GET | `/prikaziDestinacijeKategorije/{nazivKategorije}` | Destinacije iz jedne kategorije |
| POST | `/dodajNovuDestinaciju` | Nova destinacija |
| POST | `/dodajNovuKategoriju` | Nova kategorija |
| POST | `/azuriraj/kategorija/{idKategorija}` | Izmena kategorije |

### favorite-service
| Metoda | Putanja | Opis |
|---|---|---|
| GET | `/omiljeno` | Sve aktivne omiljene destinacije |
| GET | `/omiljeno/destinacija/{idDestinacija}` | Omiljeni zapisi za jednu destinaciju |
| POST | `/novi` | Dodavanje omiljene destinacije (`email`, `idDestinacije`, `aktivno`) |
| POST | `/azurirajStatus/idOmiljeno/{idOmiljeno}/aktivno/{aktivno}` | Promena statusa jednog zapisa |
| POST | `/azurirajStatus/emailKorisnika/{email}/aktivno/{aktivno}` | Promena statusa svih zapisa korisnika |

### online-agency-service
| Metoda | Putanja | Opis |
|---|---|---|
| GET | `/ukupnoDestinacijaKategorije/{nazivKategorije}` | Broj destinacija u kategoriji |
| GET | `/naziviDestinacijaKategorije/{nazivKategorije}` | Nazivi destinacija u kategoriji |
| GET | `/korisnici/omiljenaDestinacija/{idDestinacija}` | Email adrese korisnika kojima je destinacija omiljena |
| POST | `/novi` | Dodavanje omiljene destinacije preko `favorite-service` |

### Pristup preko API Gateway-a

Gateway automatski rutira zahteve ka servisima registrovanim u Eureki, po imenu servisa:

```
http://localhost:8765/{ime-servisa}/{putanja}
```

Na primer: `GET http://localhost:8765/travel-service/sveDestinacije`

Svi zahtevi kroz gateway zahtevaju **Basic Auth** zaglavlje (`Authorization: Basic ...`).
Postoji i prečica `GET /home`, koja vodi na listu korisnika u `user-service`.

## Pokretanje

### Preduslovi
- Java 21
- Docker i Docker Compose
- MySQL server sa bazom `rzkprojekat` (korisnik `root`, port `3306`)

### 1. Pravljenje Docker image-a

U svakom modulu pokrenuti:

```bash
./mvnw spring-boot:build-image -DskipTests
```

Ovo pravi image-e oblika `rzk/<ime-servisa>:0.1`.

### 2. Pokretanje svih servisa

Iz korenskog foldera projekta:

```bash
docker compose up
```

Servisi se povezuju na MySQL na računaru domaćinu preko `host.docker.internal:3306`.

### Pokretanje bez Docker-a

Servise pokrenuti ovim redosledom:
1. `naming-server`
2. `config-server`
3. `user-service`, `travel-service`, `favorite-service`
4. `online-agency-service`
5. `api-gateway`

Eureka kontrolna tabla je dostupna na `http://localhost:8761`.

## Autor

**Katarina Bakić** – [github.com/KatarinaBakic](https://github.com/KatarinaBakic)
