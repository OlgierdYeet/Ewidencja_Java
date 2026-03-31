package model;

public class Handlowiec extends Pracownik {
    private static final long serialVersionUID = 1L;

    private double prowizja;
    private double limitProwizji;

    public Handlowiec(String pesel, String imie, String nazwisko,
                      double wynagrodzenie, String telefonSluzbowy,
                      double prowizja, double limitProwizji) {
        super(pesel, imie, nazwisko, wynagrodzenie, telefonSluzbowy);
        this.prowizja = prowizja;
        this.limitProwizji = limitProwizji;
    }

    public double getProwizja() {
        return prowizja;
    }

    public void setProwizja(double prowizja) {
        this.prowizja = prowizja;
    }

    public double getLimitProwizji() {
        return limitProwizji;
    }

    public void setLimitProwizji(double limitProwizji) {
        this.limitProwizji = limitProwizji;
    }

    @Override
    public String getStanowisko() {
        return "Handlowiec";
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
        sb.append("Prowizja (%)             : ").append((int)prowizja).append("\n");
        sb.append("Limit prowizji/miesiąc (zł) : ").append((int)limitProwizji);
        return sb.toString();
    }
}