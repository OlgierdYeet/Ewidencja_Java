package model;

import java.io.Serializable;


public abstract class Pracownik implements Serializable {
    private static final long serialVersionUID = 1L;

    private String pesel;
    private String imie;
    private String nazwisko;
    private double wynagrodzenie;
    private String telefonSluzbowy;

    public Pracownik(String pesel, String imie, String nazwisko,
                     double wynagrodzenie, String telefonSluzbowy) {
        this.pesel = pesel;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.wynagrodzenie = wynagrodzenie;
        this.telefonSluzbowy = telefonSluzbowy;
    }

    public String getPesel() {
        return pesel;
    }

    public String getImie() {
        return imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public double getWynagrodzenie() {
        return wynagrodzenie;
    }

    public String getTelefonSluzbowy() {
        return telefonSluzbowy != null && !telefonSluzbowy.isEmpty() ? telefonSluzbowy : "- brak -";
    }

    public void setPesel(String pesel) {
        this.pesel = pesel;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public void setWynagrodzenie(double wynagrodzenie) {
        this.wynagrodzenie = wynagrodzenie;
    }

    public void setTelefonSluzbowy(String telefonSluzbowy) {
        this.telefonSluzbowy = telefonSluzbowy;
    }

    public abstract String getStanowisko();

    public abstract String getSzczegoly();


    public static boolean walidujPesel(String pesel) {
        if (pesel == null || pesel.length() != 11) {
            return false;
        }

        try {
            int[] cyfry = new int[11];
            for (int i = 0; i < 11; i++) {
                cyfry[i] = Character.getNumericValue(pesel.charAt(i));
                if (cyfry[i] < 0 || cyfry[i] > 9) {
                    return false;
                }
            }

            int suma = cyfry[0] + 3*cyfry[1] + 7*cyfry[2] + 9*cyfry[3] +
                    cyfry[4] + 3*cyfry[5] + 7*cyfry[6] + 9*cyfry[7] +
                    cyfry[8] + 3*cyfry[9] + cyfry[10];

            return suma % 10 == 0;
        } catch (Exception e) {
            return false;
        }
    }
}