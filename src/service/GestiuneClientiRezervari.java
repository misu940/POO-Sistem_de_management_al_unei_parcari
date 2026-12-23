package service;

import exceptions.DateInvalideException;
import exceptions.VehiculInexistentException;
import model.Abonament;
import model.Client;
import model.LocParcare;
import model.Rezervare;
import model.TipLoc;
import model.Vehicul;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class GestiuneClientiRezervari {
    // Cheia este numărul de înmatriculare (normalizat cu majuscule) pentru verificare rapidă O(1)
    private Map<String, Abonament> abonamente;
    private Queue<Rezervare> coadaRezervari;
    private List<Client> clienti;

    public GestiuneClientiRezervari() {
        this.abonamente = new HashMap<>();
        this.coadaRezervari = new LinkedList<>();
        this.clienti = new ArrayList<>();
    }

    public void adaugaClient(Client client) throws DateInvalideException {
        if (client == null || client.getNume() == null || client.getNume().trim().isEmpty()) {
            throw new DateInvalideException("Datele clientului sunt invalide.");
        }
        if (clienti.contains(client)) {
            throw new DateInvalideException("Clientul exista deja in sistem.");
        }
        clienti.add(client);
    }

    public boolean stergeClient(Client client) {
        return clienti.remove(client);
    }

    public List<Client> getClienti() {
        return Collections.unmodifiableList(clienti);
    }

    public void adaugaAbonament(Abonament abonament) throws DateInvalideException {
        if (abonament == null) {
            throw new DateInvalideException("Abonamentul nu poate fi null.");
        }
        if (abonament.getId() == null || abonament.getId().trim().isEmpty()) {
            throw new DateInvalideException("ID-ul abonamentului este obligatoriu.");
        }
        if (abonament.getTitular() == null || abonament.getTitular().trim().isEmpty()) {
            throw new DateInvalideException("Titularul abonamentului este obligatoriu.");
        }
        if (abonament.getNumarInmatriculare() == null || abonament.getNumarInmatriculare().trim().isEmpty()) {
            throw new DateInvalideException("Numarul de inmatriculare este obligatoriu.");
        }
        if (abonament.getTarifLunar() <= 0) {
            throw new DateInvalideException("Tariful lunar trebuie sa fie mai mare decat 0.");
        }

        String cheie = normalizeazaNumar(abonament.getNumarInmatriculare());
        if (abonamente.containsKey(cheie)) {
            throw new DateInvalideException("Exista deja un abonament pentru numarul " + cheie + ".");
        }

        abonamente.put(cheie, abonament);
    }

    public void activeazaAbonament(String numarInmatriculare) throws DateInvalideException {
        Abonament ab = obtineAbonamentObligatoriu(numarInmatriculare);
        ab.setActiv(true);
    }

    public void dezactiveazaAbonament(String numarInmatriculare) throws DateInvalideException {
        Abonament ab = obtineAbonamentObligatoriu(numarInmatriculare);
        ab.setActiv(false);
    }

    public void stergeAbonament(String numarInmatriculare) throws DateInvalideException {
        String cheie = normalizeazaNumar(numarInmatriculare);
        if (!abonamente.containsKey(cheie)) {
            throw new DateInvalideException("Nu exista abonament pentru numarul " + cheie + ".");
        }
        abonamente.remove(cheie);
    }

    public boolean areAbonamentActiv(String numarInmatriculare) {
        if (numarInmatriculare == null || numarInmatriculare.trim().isEmpty()) {
            return false;
        }
        Abonament ab = abonamente.get(normalizeazaNumar(numarInmatriculare));
        return ab != null && ab.isActiv();
    }

    public Collection<Abonament> getToateAbonamentele() {
        return Collections.unmodifiableCollection(abonamente.values());
    }

    private Abonament obtineAbonamentObligatoriu(String numarInmatriculare) throws DateInvalideException {
        if (numarInmatriculare == null || numarInmatriculare.trim().isEmpty()) {
            throw new DateInvalideException("Numarul de inmatriculare este invalid.");
        }
        String cheie = normalizeazaNumar(numarInmatriculare);
        Abonament ab = abonamente.get(cheie);
        if (ab == null) {
            throw new DateInvalideException("Nu a fost gasit niciun abonament pentru " + cheie + ".");
        }
        return ab;
    }

    public void adaugaRezervare(Rezervare rezervare) throws DateInvalideException {
        if (rezervare == null) {
            throw new DateInvalideException("Rezervarea nu poate fi null.");
        }
        if (rezervare.getNumarInmatriculare() == null || rezervare.getNumarInmatriculare().trim().isEmpty()) {
            throw new DateInvalideException("Numarul de inmatriculare este obligatoriu pentru rezervare.");
        }
        if (rezervare.getTipLocDorit() == null) {
            throw new DateInvalideException("Tipul de loc dorit trebuie specificat.");
        }

        // Previne introducerea aceluiași vehicul de două ori în coadă
        for (Rezervare r : coadaRezervari) {
            if (r.getNumarInmatriculare().equalsIgnoreCase(rezervare.getNumarInmatriculare())) {
                throw new DateInvalideException("Exista deja o rezervare in asteptare pentru " + rezervare.getNumarInmatriculare() + ".");
            }
        }

        coadaRezervari.offer(rezervare);
    }

    public Rezervare extragePrimaRezervareEligibila(TipLoc tipLocEliberat) {
        if (tipLocEliberat == null) {
            return null;
        }
        Iterator<Rezervare> iterator = coadaRezervari.iterator();
        while (iterator.hasNext()) {
            Rezervare r = iterator.next();
            if (r.getTipLocDorit() == tipLocEliberat) {
                iterator.remove(); // ștergere sigură din coadă în timpul iterării
                return r;
            }
        }
        return null;
    }

    public boolean anuleazaRezervare(String idRezervare) {
        if (idRezervare == null) {
            return false;
        }
        return coadaRezervari.removeIf(r -> idRezervare.equals(r.getId()));
    }

    public List<Rezervare> getCoadaRezervari() {
        return Collections.unmodifiableList(new ArrayList<>(coadaRezervari));
    }

    public LocParcare cautaVehicul(Collection<LocParcare> locuri, String numarInmatriculare)
            throws VehiculInexistentException {
        if (locuri == null || numarInmatriculare == null || numarInmatriculare.trim().isEmpty()) {
            throw new VehiculInexistentException("Vehiculul cu numarul '" + numarInmatriculare + "' nu a fost gasit.");
        }

        for (LocParcare loc : locuri) {
            Vehicul v = loc.getVehiculCurent();
            if (loc.isOcupat() && v != null
                    && v.getNumarInmatriculare().equalsIgnoreCase(numarInmatriculare.trim())) {
                return loc;
            }
        }
        throw new VehiculInexistentException("Vehiculul cu numarul '" + numarInmatriculare + "' nu se afla in parcare.");
    }

    public List<LocParcare> cautaVehicul(Collection<LocParcare> locuri, String marca, String culoare) {
        List<LocParcare> rezultate = new ArrayList<>();
        if (locuri == null) {
            return rezultate;
        }

        for (LocParcare loc : locuri) {
            Vehicul v = loc.getVehiculCurent();
            if (!loc.isOcupat() || v == null) {
                continue;
            }

            boolean potrivesteMarca = (marca == null || marca.trim().isEmpty())
                    || v.getMarca().equalsIgnoreCase(marca.trim());
            boolean potrivesteCuloare = (culoare == null || culoare.trim().isEmpty())
                    || v.getCuloare().equalsIgnoreCase(culoare.trim());

            if (potrivesteMarca && potrivesteCuloare) {
                rezultate.add(loc);
            }
        }
        return rezultate;
    }

    public List<LocParcare> filtreazaLocuri(Collection<LocParcare> locuri, Integer etaj, TipLoc tip, Boolean doarLibere) {
        List<LocParcare> rezultate = new ArrayList<>();
        if (locuri == null) {
            return rezultate;
        }

        for (LocParcare loc : locuri) {
            if (etaj != null && loc.getEtaj() != etaj) {
                continue;
            }
            if (tip != null && loc.getTipLoc() != tip) {
                continue;
            }
            if (doarLibere != null) {
                if (doarLibere && loc.isOcupat()) {
                    continue;
                }
                if (!doarLibere && !loc.isOcupat()) {
                    continue;
                }
            }
            rezultate.add(loc);
        }
        return rezultate;
    }

    private String normalizeazaNumar(String numarInmatriculare) {
        return numarInmatriculare.trim().toUpperCase();
    }
}