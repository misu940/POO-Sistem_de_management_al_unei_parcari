package model;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Client {
    private String nume;
    private String telefon;
    private Set<Vehicul> vehicule;

    public Client(String nume, String telefon) {
        this.nume = nume;
        this.telefon = telefon;
        this.vehicule = new LinkedHashSet<>();
    }

    public boolean adaugaVehicul(Vehicul vehicul) {
        if (vehicul == null) {
            return false;
        }
        return vehicule.add(vehicul);
    }

    public boolean stergeVehicul(Vehicul vehicul) {
        if (vehicul == null) {
            return false;
        }
        return vehicule.remove(vehicul);
    }

    public boolean stergeVehiculDupaNumar(String numarInmatriculare) {
        if (numarInmatriculare == null) {
            return false;
        }
        return vehicule.removeIf(v -> v.getNumarInmatriculare().equalsIgnoreCase(numarInmatriculare));
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public Set<Vehicul> getVehicule() {
        return Collections.unmodifiableSet(vehicule);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return Objects.equals(nume, client.nume) && Objects.equals(telefon, client.telefon);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nume, telefon);
    }

    @Override
    public String toString() {
        return "Client{" +
                "nume='" + nume + '\'' +
                ", telefon='" + telefon + '\'' +
                ", numarVehicule=" + vehicule.size() +
                '}';
    }
}