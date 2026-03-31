package model;

import java.io.*;
import java.util.*;
import java.util.zip.*;


public class Ewidencja implements Serializable {
    private static final long serialVersionUID = 1L;

    private HashMap<String, Pracownik> pracownicy;

    public Ewidencja() {
        pracownicy = new HashMap<>();
    }


    public boolean dodajPracownika(Pracownik pracownik) throws IllegalArgumentException {
        if (pracownik == null) {
            throw new IllegalArgumentException("Pracownik nie może być null");
        }

        if (pracownicy.containsKey(pracownik.getPesel())) {
            throw new IllegalArgumentException("Pracownik o podanym numerze PESEL już istnieje");
        }

        pracownicy.put(pracownik.getPesel(), pracownik);
        return true;
    }


    public Pracownik usunPracownika(String pesel) throws IllegalArgumentException {
        if (!pracownicy.containsKey(pesel)) {
            throw new IllegalArgumentException("Nie znaleziono pracownika o podanym numerze PESEL");
        }

        return pracownicy.remove(pesel);
    }


    public Pracownik getPracownik(String pesel) {
        return pracownicy.get(pesel);
    }


    public boolean czyIstnieje(String pesel) {
        return pracownicy.containsKey(pesel);
    }


    public List<Pracownik> getPracownicy() {
        return new ArrayList<>(pracownicy.values());
    }


    public int getLiczbaPracownikow() {
        return pracownicy.size();
    }


    public void zapiszDoGZIP(String nazwaPliku) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(nazwaPliku);
             GZIPOutputStream gzos = new GZIPOutputStream(fos);
             ObjectOutputStream oos = new ObjectOutputStream(gzos)) {
            oos.writeObject(this);
        }
    }


    public static Ewidencja odczytajZGZIP(String nazwaPliku) throws IOException, ClassNotFoundException {
        try (FileInputStream fis = new FileInputStream(nazwaPliku);
             GZIPInputStream gzis = new GZIPInputStream(fis);
             ObjectInputStream ois = new ObjectInputStream(gzis)) {
            return (Ewidencja) ois.readObject();
        }
    }


    public void zapiszDoZIP(String nazwaPliku) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(nazwaPliku);
             ZipOutputStream zos = new ZipOutputStream(fos)) {

            ZipEntry entry = new ZipEntry("ewidencja.dat");
            zos.putNextEntry(entry);

            ObjectOutputStream oos = new ObjectOutputStream(zos);
            oos.writeObject(this);
            oos.flush();

            zos.closeEntry();
        }
    }


    public static Ewidencja odczytajZZIP(String nazwaPliku) throws IOException, ClassNotFoundException {
        try (FileInputStream fis = new FileInputStream(nazwaPliku);
             ZipInputStream zis = new ZipInputStream(fis)) {

            ZipEntry entry = zis.getNextEntry();
            if (entry == null) {
                throw new IOException("Plik ZIP jest pusty");
            }

            ObjectInputStream ois = new ObjectInputStream(zis);
            return (Ewidencja) ois.readObject();
        }
    }
}