package view;

import model.Pracownik;
import java.util.List;
import java.util.Scanner;


public class Widok {
    private Scanner scanner;

    public Widok() {
        scanner = new Scanner(System.in);
    }


    public void wyswietlMenuGlowne() {
        System.out.println("\nMENU");
        System.out.println("1. Lista pracowników");
        System.out.println("2. Dodaj pracownika");
        System.out.println("3. Usuń pracownika");
        System.out.println("4. Kopia zapasowa");
        System.out.print("Wybór> ");
    }


    public void wyswietlListePracownikow(List<Pracownik> pracownicy, int pozycja) {
        if (pracownicy.isEmpty()) {
            System.out.println("\nBrak pracowników w systemie.");
            czekajNaEnter();
            return;
        }

        System.out.println("\n1. Lista pracowników");
        System.out.println(pracownicy.get(pozycja).getSzczegoly());
        System.out.println("\n[Pozycja: " + (pozycja + 1) + "/" + pracownicy.size() + "]");
        System.out.println("[Enter] – następny");
        System.out.println("[Q] – powrót");
    }

    public void wyswietlNaglowekDodawania() {
        System.out.println("\n2. Dodaj pracownika");
    }

    public void wyswietlPodsumowaniePracownika(String szczegoly) {
        System.out.println("------------------------------------------------------------------");
        System.out.println(szczegoly);
        System.out.println("------------------------------------------------------------------");
        System.out.println("[Enter] – zapisz");
        System.out.println("[Q] – porzuć");
    }


    public void wyswietlNaglowekUsuwania() {
        System.out.println("\n3. Usuń pracownika");
    }


    public void wyswietlPodsumowanieUsuwania(String szczegoly) {
        System.out.println("------------------------------------------------------------------");
        System.out.println(szczegoly);
        System.out.println("------------------------------------------------------------------");
        System.out.println("[Enter] – potwierdź");
        System.out.println("[Q] – porzuć");
    }

    public void wyswietlMenuKopiiZapasowej() {
        System.out.println("\n4. Kopia zapasowa");
    }

    public void wyswietlBlad(String komunikat) {
        System.out.println("\n[BŁĄD] " + komunikat);
    }

    public void wyswietlKomunikat(String komunikat) {
        System.out.println("\n" + komunikat);
    }

    public String pobierzWybor() {
        return scanner.nextLine().trim();
    }

    public String pobierzTypPracownika() {
        System.out.print("[D]yrektor/[H]handlowiec: ");
        return scanner.nextLine().trim().toUpperCase();
    }

    public String pobierzTekst(String pole) {
        System.out.print(pole + " : ");
        return scanner.nextLine().trim();
    }

    public double pobierzLiczbe(String pole) {
        while (true) {
            try {
                System.out.print(pole + " : ");
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("[BŁĄD] Wprowadź poprawną liczbę.");
            }
        }
    }

    public String pobierzOpcjeKopiiZapasowej() {
        System.out.print("[Z]achowaj/[O]dtwórz : ");
        return scanner.nextLine().trim().toUpperCase();
    }

    public String pobierzTypKompresji() {
        System.out.print("Kompresja [G]zip/[Z]ip : ");
        return scanner.nextLine().trim().toUpperCase();
    }

    public String pobierzNazwePliku() {
        System.out.print("Nazwa pliku : ");
        return scanner.nextLine().trim();
    }

    public void wyswietlSeparator() {
        System.out.println("------------------------------------------------------------------");
    }

    public void czekajNaEnter() {
        System.out.print("\n[Naciśnij Enter aby kontynuować]");
        scanner.nextLine();
    }

    public boolean pobierzPotwierdzenie() {
        String wybor = scanner.nextLine().trim().toUpperCase();
        return !wybor.equals("Q");
    }

    public void zamknij() {
        scanner.close();
    }
}