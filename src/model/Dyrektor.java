package model;


public class Dyrektor extends Pracownik {
    private static final long serialVersionUID = 1L;

    private double dodatekSluzbowy;
    private String kartaSluzbowa;
    private double limitKosztow;

    public Dyrektor(String pesel, String imie, String nazwisko,
                    double wynagrodzenie, String telefonSluzbowy,
                    double dodatekSluzbowy, String kartaSluzbowa,
                    double limitKosztow) {
        super(pesel, imie, nazwisko, wynagrodzenie, telefonSluzbowy);
        this.dodatekSluzbowy = dodatekSluzbowy;
        this.kartaSluzbowa = kartaSluzbowa;
        this.limitKosztow = limitKosztow;
    }

    public double getDodatekSluzbowy() {
        return dodatekSluzbowy;
    }

    public void setDodatekSluzbowy(double dodatekSluzbowy) {
        this.dodatekSluzbowy = dodatekSluzbowy;
    }

    public String getKartaSluzbowa() {
        return kartaSluzbowa;
    }

    public void setKartaSluzbowa(String kartaSluzbowa) {
        this.kartaSluzbowa = kartaSluzbowa;
    }

    public double getLimitKosztow() {
        return limitKosztow;
    }

    public void setLimitKosztow(double limitKosztow) {
        this.limitKosztow = limitKosztow;
    }

    @Override
    public String getStanowisko() {
        return "Dyrektor";
    }

    @Override
    public String getSzczegoly() {
        StringBuilder sb = new StringBuilder();
        sb.append("Identyfikator PESEL      : ").append(getPesel()).append("\n");
        sb.append("Imię                     : ").append(getImie()).append("\n");
        sb.append("Nazwisko                 : ").append(getNazwisko()).append("\n");
        sb.append("Stanowisko               : ").append(getStanowisko()).append("\n");
        sb.append("Wynagrodzenie (zł)       : ").append((int)getWynagrodzenie()).append("\n");
        sb.append("Telefon służbowy numer   : ").append(getTelefonSluzbowy()).append("\n");
        sb.append("Dodatek służbowy (zł)    : ").append((int)dodatekSluzbowy).append("\n");
        sb.append("Karta służbowa numer     : ").append(kartaSluzbowa).append("\n");
        sb.append("Limit kosztów/miesiąc (zł) : ").append((int)limitKosztow);
        return sb.toString();
    }
}