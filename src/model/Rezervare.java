package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Rezervare implements Comparable<Rezervare> {
    private String id;
    private Client client;
    private String numarInmatriculare;
    private TipLoc tipLocDorit;
    private LocalDateTime momentSolicitare;

    public Rezervare(String id, Client client, String numarInmatriculare, TipLoc tipLocDorit) {
        this(id, client, numarInmatriculare, tipLocDorit, LocalDateTime.now());
    }

    public Rezervare(String id, Client client, String numarInmatriculare, TipLoc tipLocDorit, LocalDateTime momentSolicitare) {
        this.id = id;
        this.client = client;
        this.numarInmatriculare = numarInmatriculare;
        this.tipLocDorit = tipLocDorit;
        this.momentSolicitare = momentSolicitare;
    }

    @Override
    public int compareTo(Rezervare alta) {
        return this.momentSolicitare.compareTo(alta.momentSolicitare);
    }

    public String getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public String getNumarInmatriculare() {
        return numarInmatriculare;
    }

    public void setNumarInmatriculare(String numarInmatriculare) {
        this.numarInmatriculare = numarInmatriculare;
    }

    public TipLoc getTipLocDorit() {
        return tipLocDorit;
    }

    public void setTipLocDorit(TipLoc tipLocDorit) {
        this.tipLocDorit = tipLocDorit;
    }

    public LocalDateTime getMomentSolicitare() {
        return momentSolicitare;
    }

    public void setMomentSolicitare(LocalDateTime momentSolicitare) {
        this.momentSolicitare = momentSolicitare;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Rezervare rezervare = (Rezervare) o;
        return Objects.equals(id, rezervare.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return "Rezervare{" +
                "id='" + id + '\'' +
                ", client=" + (client != null ? client.getNume() : "N/A") +
                ", nr='" + numarInmatriculare + '\'' +
                ", tipLoc=" + tipLocDorit +
                ", solicitataLa=" + momentSolicitare.format(fmt) +
                '}';
    }
}