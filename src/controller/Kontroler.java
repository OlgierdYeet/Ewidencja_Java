package controller;

import model.*;
import view.Widok;
import java.util.List;
import java.io.IOException;


public class Kontroler {
    private Ewidencja ewidencja;
    private Widok widok;

    public Kontroler() {
        ewidencja = new Ewidencja();
        widok = new Widok();
    }

    public void uruchom() {
        boolean dzialanie = true;

        while (dzialanie) {
            widok.wyswietlMenuGlowne();
            String wybor = widok.pobierzWybor();

            switch (wybor) {
                case "1":
                    wyswietlListePracownikow();
                    break;
                case "2":
                    dodajPracownika();
                    break;
                case "3":
                    usunPracownika();
                    break;
                case "4":
                    kopiaZapasowa();
                    break;
                case "0":
                case "Q":
                case "q":
                    dzialanie = false;
                    break;
                default:
                    widok.wyswietlBlad("Nieprawidłowy wybór.");
            }
        }

        widok.zamknij();
    }

    private void wyswietlListePracownikow() {
        List<Pracownik> pracownicy = ewidencja.getPracownicy();

        if (pracownicy.isEmpty()) {
            widok.wyswietlKomunikat("Brak pracowników w systemie.");
            widok.czekajNaEnter();
            return;
        }

        int pozycja = 0;
        boolean przeglad = true;

        while (przeglad) {
            widok.wyswietlListePracownikow(pracownicy, pozycja);
            String wybor = widok.pobierzWybor().toUpperCase();

            if (wybor.equals("Q")) {
                przeglad = false;
            } else {
                pozycja = (pozycja + 1) % pracownicy.size();
            }
        }
    }

    private void dodajPracownika() {
        widok.wyswietlNaglowekDodawania();

        String typ = widok.pobierzTypPracownika();

        if (!typ.equals("D") && !typ.equals("H")) {
            widok.wyswietlBlad("Nieprawidłowy typ pracownika.");
            return;
        }

        widok.wyswietlSeparator();

        try {
            String pesel = pobierzWalidowanyPesel();
            if (pesel == null) return;

            String imie = widok.pobierzTekst("Imię");
            String nazwisko = widok.pobierzTekst("Nazwisko");
            double wynagrodzenie = widok.pobierzLiczbe("Wynagrodzenie (zł)");
            String telefon = widok.pobierzTekst("Telefon służbowy numer");

            Pracownik pracownik;

            if (typ.equals("D")) {
                double dodatek = widok.pobierzLiczbe("Dodatek służbowy (zł)");
                String karta = widok.pobierzTekst("Karta służbowa numer");
                double limit = widok.pobierzLiczbe("Limit kosztów/miesiąc (zł)");

                pracownik = new Dyrektor(pesel, imie, nazwisko, wynagrodzenie,
                        telefon, dodatek, karta, limit);
            } else {
                double prowizja = widok.pobierzLiczbe("Prowizja (%)");
                double limitProwizji = widok.pobierzLiczbe("Limit prowizji/miesiąc (zł)");

                pracownik = new Handlowiec(pesel, imie, nazwisko, wynagrodzenie,
                        telefon, prowizja, limitProwizji);
            }

            widok.wyswietlPodsumowaniePracownika(pracownik.getSzczegoly());

            if (widok.pobierzPotwierdzenie()) {
                ewidencja.dodajPracownika(pracownik);
                widok.wyswietlKomunikat("Pracownik został dodany.");
            } else {
                widok.wyswietlKomunikat("Anulowano dodawanie pracownika.");
            }

        } catch (IllegalArgumentException e) {
            widok.wyswietlBlad(e.getMessage());
        } catch (Exception e) {
            widok.wyswietlBlad("Wystąpił nieoczekiwany błąd: " + e.getMessage());
        }

        widok.czekajNaEnter();
    }


    private String pobierzWalidowanyPesel() {
        while (true) {
            String pesel = widok.pobierzTekst("Identyfikator PESEL");

            if (pesel.isEmpty() || pesel.equalsIgnoreCase("Q")) {
                return null;
            }

            if (!Pracownik.walidujPesel(pesel)) {
                widok.wyswietlBlad("Nieprawidłowy numer PESEL (błędna suma kontrolna).");
                continue;
            }

            if (ewidencja.czyIstnieje(pesel)) {
                widok.wyswietlBlad("Pracownik o podanym numerze PESEL już istnieje.");
                continue;
            }

            return pesel;
        }
    }

    private void usunPracownika() {
        widok.wyswietlNaglowekUsuwania();

        String pesel = widok.pobierzTekst("Podaj Identyfikator PESEL");

        if (pesel.isEmpty() || pesel.equalsIgnoreCase("Q")) {
            return;
        }

        try {
            Pracownik pracownik = ewidencja.getPracownik(pesel);

            if (pracownik == null) {
                widok.wyswietlBlad("Nie znaleziono pracownika o podanym numerze PESEL.");
                widok.czekajNaEnter();
                return;
            }

            widok.wyswietlPodsumowanieUsuwania(pracownik.getSzczegoly());

            if (widok.pobierzPotwierdzenie()) {
                ewidencja.usunPracownika(pesel);
                widok.wyswietlKomunikat("Pracownik został usunięty.");
            } else {
                widok.wyswietlKomunikat("Anulowano usuwanie pracownika.");
            }

        } catch (Exception e) {
            widok.wyswietlBlad(e.getMessage());
        }

        widok.czekajNaEnter();
    }

    private void kopiaZapasowa() {
        widok.wyswietlMenuKopiiZapasowej();

        String opcja = widok.pobierzOpcjeKopiiZapasowej();

        if (!opcja.equals("Z") && !opcja.equals("O")) {
            widok.wyswietlBlad("Nieprawidłowa opcja.");
            return;
        }

        widok.wyswietlSeparator();

        try {
            if (opcja.equals("Z")) {
                String typKompresji = widok.pobierzTypKompresji();

                if (!typKompresji.equals("G") && !typKompresji.equals("Z")) {
                    widok.wyswietlBlad("Nieprawidłowy typ kompresji.");
                    return;
                }

                String nazwaPliku = widok.pobierzNazwePliku();

                if (nazwaPliku.isEmpty()) {
                    widok.wyswietlBlad("Nazwa pliku nie może być pusta.");
                    return;
                }

                if (!nazwaPliku.contains(".")) {
                    nazwaPliku += (typKompresji.equals("G") ? ".gzip" : ".zip");
                }

                widok.wyswietlSeparator();
                widok.wyswietlKomunikat("[Enter] – potwierdź");
                widok.wyswietlKomunikat("[Q] – porzuć");

                if (widok.pobierzPotwierdzenie()) {
                    if (typKompresji.equals("G") || nazwaPliku.toLowerCase().endsWith(".gzip")
                            || nazwaPliku.toLowerCase().endsWith(".gz")) {
                        ewidencja.zapiszDoGZIP(nazwaPliku);
                    } else {
                        ewidencja.zapiszDoZIP(nazwaPliku);
                    }
                    widok.wyswietlKomunikat("Kopia zapasowa została zapisana: " + nazwaPliku);
                } else {
                    widok.wyswietlKomunikat("Anulowano zapis kopii zapasowej.");
                }

            } else {

                String nazwaPliku = widok.pobierzNazwePliku();

                if (nazwaPliku.isEmpty()) {
                    widok.wyswietlBlad("Nazwa pliku nie może być pusta.");
                    return;
                }

                widok.wyswietlSeparator();
                widok.wyswietlKomunikat("[Enter] – potwierdź");
                widok.wyswietlKomunikat("[Q] – porzuć");

                if (widok.pobierzPotwierdzenie()) {
                    if (nazwaPliku.toLowerCase().endsWith(".gzip")
                            || nazwaPliku.toLowerCase().endsWith(".gz")) {
                        ewidencja = Ewidencja.odczytajZGZIP(nazwaPliku);
                    } else {
                        ewidencja = Ewidencja.odczytajZZIP(nazwaPliku);
                    }
                    widok.wyswietlKomunikat("Kopia zapasowa została wczytana: " + nazwaPliku);
                    widok.wyswietlKomunikat("Liczba pracowników: " + ewidencja.getLiczbaPracownikow());
                } else {
                    widok.wyswietlKomunikat("Anulowano odczyt kopii zapasowej.");
                }
            }

        } catch (IOException e) {
            widok.wyswietlBlad("Błąd operacji na pliku: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            widok.wyswietlBlad("Nieprawidłowy format pliku.");
        } catch (Exception e) {
            widok.wyswietlBlad("Wystąpił nieoczekiwany błąd: " + e.getMessage());
        }

        widok.czekajNaEnter();
    }
}