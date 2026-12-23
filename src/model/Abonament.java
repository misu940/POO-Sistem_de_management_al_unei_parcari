package model;

import java.util.Objects;

public class Abonament implements Platibil, Exportabil {
    private String id;
    private String titular;
    private String numarInmatriculare;
    private double tarifLunar;
    private boolean activ;
    private boolean platit;

    public Abonament(String id, String titular, String numarInmatriculare, double tarifLunar) {
        this.id = id;
        this.titular = titular;
        this.numarInmatriculare = numarInmatriculare;
        this.tarifLunar = tarifLunar;
        this.activ = true;
        this.platit = false;
    }

    // --- Metode din Platibil ---
    @Override
    public double calculeazaCost() {
        return tarifLunar;
    }

    @Override
    public boolean estePlatit() {
        return platit;
    }

    @Override
    public void achita() {
        this.platit = true;
    }

    // --- Metodă din Exportabil (verifică numele exact în Exportabil.java!) ---
    @Override
    public String exportaText() {
        return "=== DOVADA ABONAMENT PARCARE ===\n" +
                "ID Abonament: " + id + "\n" +
                "Titular: " + titular + "\n" +
                "Numar inmatriculare: " + numarInmatriculare + "\n" +
                "Tarif lunar: " + tarifLunar + " RON\n" +
                "Status: " + (activ ? "ACTIV" : "INACTIV") + "\n" +
                "Plata: " + (platit ? "ACHITAT" : "NEACHITAT") + "\n" +
                "================================";
    }

    // --- Getters & Setters ---
    public String getId() {
        return id;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getNumarInmatriculare() {
        return numarInmatriculare;
    }

    public void setNumarInmatriculare(String numarInmatriculare) {
        this.numarInmatriculare = numarInmatriculare;
    }

    public double getTarifLunar() {
        return tarifLunar;
    }

    public void setTarifLunar(double tarifLunar) {
        this.tarifLunar = tarifLunar;
    }

    public boolean isActiv() {
        return activ;
    }

    public void setActiv(boolean activ) {
        this.activ = activ;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Abonament abonament = (Abonament) o;
        return Objects.equals(id, abonament.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Abonament{" +
                "id='" + id + '\'' +
                ", titular='" + titular + '\'' +
                ", nr='" + numarInmatriculare + '\'' +
                ", tarif=" + tarifLunar +
                ", activ=" + activ +
                ", platit=" + platit +
                '}';
    }
}