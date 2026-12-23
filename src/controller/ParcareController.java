package controller;

import exceptions.DateInvalideException;
import exceptions.ParcarePlinaException;
import exceptions.VehiculInexistentException;
import model.Abonament;
import model.Autoturism;
import model.Client;
import model.LocParcare;
import model.Motocicleta;
import model.Rezervare;
import model.TichetParcare;
import model.TipLoc;
import model.Vehicul;
import model.VehiculElectric;
import service.GestiuneClientiRezervari;
import service.GestiuneParcare;
import service.ManagerFisiere;
import view.ParcareView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class ParcareController {

    private ParcareView view;
    private GestiuneParcare gestiuneParcare;
    private GestiuneClientiRezervari gestiuneClienti;
    private ManagerFisiere managerFisiere;

    public ParcareController(ParcareView view,
                             GestiuneParcare gestiuneParcare,
                             GestiuneClientiRezervari gestiuneClienti,
                             ManagerFisiere managerFisiere) {
        this.view = view;
        this.gestiuneParcare = gestiuneParcare;
        this.gestiuneClienti = gestiuneClienti;
        this.managerFisiere = managerFisiere;

        this.view.addSalveazaFisierListener(new SalveazaFisierListener());
        this.view.addIncarcaFisierListener(new IncarcaFisierListener());
        this.view.addExportChitantaListener(new ExportChitantaListener());

        this.view.addParcheazaListener(new ParcheazaListener());
        this.view.addElibereazaListener(new ElibereazaListener());

        this.view.addAdaugaLocListener(new AdaugaLocListener());
        this.view.addModificaTipLocListener(new ModificaTipLocListener());
        this.view.addStergeLocListener(new StergeLocListener());

        this.view.addAdaugaAbonamentListener(new AdaugaAbonamentListener());
        this.view.addActiveazaAbonamentListener(new ActiveazaAbonamentListener());
        this.view.addDezactiveazaAbonamentListener(new DezactiveazaAbonamentListener());
        this.view.addStergeAbonamentListener(new StergeAbonamentListener());
        this.view.addExportAbonamentListener(new ExportAbonamentListener());

        this.view.addAdaugaRezervareListener(new AdaugaRezervareListener());
        this.view.addAnuleazaRezervareListener(new AnuleazaRezervareListener());

        this.view.addCautaNrListener(new CautaNrListener());
        this.view.addCautaMarcaCuloareListener(new CautaMarcaCuloareListener());
        this.view.addFiltreazaLocuriListener(new FiltreazaLocuriListener());
        this.view.addActualizeazaStatisticiListener(new ActualizeazaStatisticiListener());

        actualizeazaToateTabelele();
    }


    public void actualizeazaToateTabelele() {
        actualizeazaTabelLocuri();
        actualizeazaTabelTichete();
        actualizeazaTabelAbonamente();
        actualizeazaTabelRezervari();
        actualizeazaStatistici();
    }

    private void actualizeazaTabelLocuri() {
        List<Object[]> randuri = transformaLocuriInRanduri(gestiuneParcare.getToateLocurile());
        view.actualizeazaTabelLocuri(randuri);
    }

    private List<Object[]> transformaLocuriInRanduri(Collection<LocParcare> locuri) {
        List<Object[]> randuri = new ArrayList<Object[]>();
        for (LocParcare loc : locuri) {
            String status = loc.isOcupat() ? "OCUPAT" : "LIBER";
            String infoVehicul = "-";
            if (loc.getVehiculCurent() != null) {
                infoVehicul = loc.getVehiculCurent().getNumarInmatriculare()
                        + " (" + loc.getVehiculCurent().getMarca() + ")";
            }
            Object[] rand = {
                    loc.getCodLoc(),
                    loc.getEtaj(),
                    loc.getTipLoc(),
                    status,
                    infoVehicul
            };
            randuri.add(rand);
        }
        return randuri;
    }

    private void actualizeazaTabelTichete() {
        List<Object[]> randuri = new ArrayList<Object[]>();
        for (TichetParcare t : gestiuneParcare.getIstoricTichete()) {
            Object[] rand = {
                    t.getIdTichet(),
                    t.getVehicul().getNumarInmatriculare(),
                    t.getVehicul().getClass().getSimpleName(),
                    t.getLoc().getCodLoc(),
                    t.getOreStationate(),
                    t.calculeazaCost(),
                    t.estePlatit() ? "DA" : "NU"
            };
            randuri.add(rand);
        }
        view.actualizeazaTabelTichete(randuri);
    }

    private void actualizeazaTabelAbonamente() {
        List<Object[]> randuri = new ArrayList<Object[]>();
        for (Abonament ab : gestiuneClienti.getToateAbonamentele()) {
            Object[] rand = {
                    ab.getId(),
                    ab.getTitular(),
                    ab.getNumarInmatriculare(),
                    ab.getTarifLunar(),
                    ab.isActiv() ? "DA" : "NU",
                    ab.estePlatit() ? "DA" : "NU"
            };
            randuri.add(rand);
        }
        view.actualizeazaTabelAbonamente(randuri);
    }

    private void actualizeazaTabelRezervari() {
        List<Object[]> randuri = new ArrayList<Object[]>();
        for (Rezervare r : gestiuneClienti.getCoadaRezervari()) {
            String numeClient = (r.getClient() != null) ? r.getClient().getNume() : "N/A";
            Object[] rand = {
                    r.getId(),
                    numeClient,
                    r.getNumarInmatriculare(),
                    r.getTipLocDorit(),
                    r.getMomentSolicitare()
            };
            randuri.add(rand);
        }
        view.actualizeazaTabelRezervari(randuri);
    }

    private void actualizeazaStatistici() {
        String text = "=== STATISTICI PARCARE ===\n\n";
        text += "Grad ocupare total: " + String.format("%.2f", gestiuneParcare.calculeazaGradOcupareTotal()) + "%\n\n";

        text += "Grad ocupare pe etaje:\n";
        Map<Integer, Double> peEtaje = gestiuneParcare.calculeazaGradOcuparePeEtaje();
        for (Map.Entry<Integer, Double> entry : peEtaje.entrySet()) {
            text += "  Etaj " + entry.getKey() + ": " + String.format("%.2f", entry.getValue()) + "%\n";
        }

        double venitTotal = gestiuneParcare.calculeazaVenitTotal(gestiuneClienti.getToateAbonamentele());
        text += "\nVenit total incasat: " + String.format("%.2f", venitTotal) + " RON\n\n";

        text += "Top tichete (sortate dupa cost):\n";
        List<TichetParcare> ticheteSortate = gestiuneParcare.getTicheteSortate();
        int contor = 1;
        for (TichetParcare t : ticheteSortate) {
            text += "  " + contor + ". " + t.getIdTichet()
                    + " - " + t.getVehicul().getNumarInmatriculare()
                    + " (" + t.calculeazaCost() + " RON)\n";
            contor++;
        }

        view.seteazaTextStatistici(text);
    }

    class ParcheazaListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String nr = view.getNrIntrare();
                String marca = view.getMarcaIntrare();
                String culoare = view.getCuloareIntrare();
                String tipVehicul = view.getTipVehiculSelectat();
                String detaliu = view.getDetaliuVehicul();
                boolean incarcare = view.isNecesitaIncarcare();
                String codLoc = view.getCodLocIntrare();

                if (nr.isEmpty() || marca.isEmpty() || culoare.isEmpty()) {
                    throw new DateInvalideException("Completati numarul, marca si culoarea vehiculului.");
                }

                Vehicul vehicul;
                if (tipVehicul.equals("Autoturism")) {
                    String caroserie = detaliu.isEmpty() ? "Sedan" : detaliu;
                    vehicul = new Autoturism(nr, marca, culoare, caroserie);
                } else if (tipVehicul.equals("Motocicleta")) {
                    int cc = Integer.parseInt(detaliu);
                    vehicul = new Motocicleta(nr, marca, culoare, cc);
                } else {
                    vehicul = new VehiculElectric(nr, marca, culoare, incarcare);
                }

                TichetParcare tichet;
                if (codLoc.isEmpty()) {
                    tichet = gestiuneParcare.parcheazaVehicul(vehicul);
                } else {
                    tichet = gestiuneParcare.parcheazaVehicul(vehicul, codLoc);
                }

                view.golesteCampuriIntrare();
                actualizeazaToateTabelele();
                view.afiseazaMesaj("Succes", "Vehicul parcat pe locul " + tichet.getLoc().getCodLoc()
                        + ". Tichet: " + tichet.getIdTichet());

            } catch (NumberFormatException nfex) {
                view.afiseazaEroare("Pentru Motocicleta, campul Caroserie / CC trebuie sa contina un numar intreg!");
            } catch (ParcarePlinaException ex) {
                view.afiseazaEroare(ex.getMessage() + "\nPuteti inregistra o rezervare in tab-ul Abonamente & Rezervari.");
            } catch (DateInvalideException ex) {
                view.afiseazaEroare(ex.getMessage());
            }
        }
    }

    class ElibereazaListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String nr = view.getNrIesire();
                int ore = Integer.parseInt(view.getOreStationate());

                LocParcare locGasit = gestiuneClienti.cautaVehicul(gestiuneParcare.getToateLocurile(), nr);
                TipLoc tipLocEliberat = locGasit.getTipLoc();

                boolean areAbonament = gestiuneClienti.areAbonamentActiv(nr);
                double cost = gestiuneParcare.elibereazaLoc(nr, ore, areAbonament);

                String mesaj = "Vehiculul " + nr + " a parasit parcarea.\n";
                if (areAbonament) {
                    mesaj += "Clientul are abonament activ. Cost de plata: 0.00 RON.";
                } else {
                    mesaj += "Cost total de plata: " + String.format("%.2f", cost) + " RON.";
                }

                // Verificare coada FIFO pentru locul eliberat
                Rezervare urmatoarea = gestiuneClienti.extragePrimaRezervareEligibila(tipLocEliberat);
                if (urmatoarea != null) {
                    mesaj += "\n\nLocul eliberat (" + tipLocEliberat + ") a fost alocat primei rezervari din coada: "
                            + urmatoarea.getId() + " (" + urmatoarea.getNumarInmatriculare() + ").";
                }

                view.golesteCampuriIesire();
                actualizeazaToateTabelele();
                view.afiseazaMesaj("Iesire inregistrata", mesaj);

            } catch (NumberFormatException nfex) {
                view.afiseazaEroare("Introduceti un numar intreg valid pentru orele stationate!");
            } catch (VehiculInexistentException ex) {
                view.afiseazaEroare(ex.getMessage());
            } catch (DateInvalideException ex) {
                view.afiseazaEroare(ex.getMessage());
            }
        }
    }

    class AdaugaLocListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String cod = view.getCodLoc();
                int etaj = Integer.parseInt(view.getEtajLoc());
                TipLoc tip = TipLoc.valueOf(view.getTipLocSelectat());

                LocParcare locNou = new LocParcare(cod, etaj, tip);
                gestiuneParcare.adaugaLoc(locNou);

                view.golesteCampuriLoc();
                actualizeazaToateTabelele();
                view.afiseazaMesaj("Succes", "Locul " + cod + " a fost adaugat.");

            } catch (NumberFormatException nfex) {
                view.afiseazaEroare("Etajul trebuie sa fie un numar intreg!");
            } catch (DateInvalideException ex) {
                view.afiseazaEroare(ex.getMessage());
            }
        }
    }

    class ModificaTipLocListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String cod = view.getCodLoc();
                if (cod.isEmpty()) {
                    cod = view.getCodLocSelectat();
                }
                if (cod == null || cod.isEmpty()) {
                    throw new DateInvalideException("Introduceti codul locului sau selectati un rand din tabel.");
                }

                TipLoc tipNou = TipLoc.valueOf(view.getTipLocSelectat());
                gestiuneParcare.modificaTipLoc(cod, tipNou);

                actualizeazaToateTabelele();
                view.afiseazaMesaj("Succes", "Tipul locului " + cod + " a fost modificat in " + tipNou + ".");

            } catch (DateInvalideException ex) {
                view.afiseazaEroare(ex.getMessage());
            }
        }
    }

    class StergeLocListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String cod = view.getCodLoc();
                if (cod.isEmpty()) {
                    cod = view.getCodLocSelectat();
                }
                if (cod == null || cod.isEmpty()) {
                    throw new DateInvalideException("Introduceti codul locului sau selectati un rand din tabel.");
                }

                gestiuneParcare.stergeLoc(cod);
                view.golesteCampuriLoc();
                actualizeazaToateTabelele();
                view.afiseazaMesaj("Succes", "Locul " + cod + " a fost sters.");

            } catch (DateInvalideException ex) {
                view.afiseazaEroare(ex.getMessage());
            }
        }
    }

    class AdaugaAbonamentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String id = view.getIdAbonament();
                String titular = view.getTitularAbonament();
                String nr = view.getNrAbonament();
                double tarif = Double.parseDouble(view.getTarifAbonament());

                Abonament ab = new Abonament(id, titular, nr, tarif);
                ab.achita();
                gestiuneClienti.adaugaAbonament(ab);

                view.golesteCampuriAbonament();
                actualizeazaToateTabelele();
                view.afiseazaMesaj("Succes", "Abonamentul " + id + " a fost creat si achitat.");

            } catch (NumberFormatException nfex) {
                view.afiseazaEroare("Tariful lunar trebuie sa fie un numar valid (ex: 150.0)!");
            } catch (DateInvalideException ex) {
                view.afiseazaEroare(ex.getMessage());
            }
        }
    }

    class ActiveazaAbonamentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String nr = obtineNrAbonamentDinView();
                gestiuneClienti.activeazaAbonament(nr);
                actualizeazaToateTabelele();
                view.afiseazaMesaj("Succes", "Abonamentul pentru " + nr + " a fost activat.");
            } catch (DateInvalideException ex) {
                view.afiseazaEroare(ex.getMessage());
            }
        }
    }

    class DezactiveazaAbonamentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String nr = obtineNrAbonamentDinView();
                gestiuneClienti.dezactiveazaAbonament(nr);
                actualizeazaToateTabelele();
                view.afiseazaMesaj("Succes", "Abonamentul pentru " + nr + " a fost dezactivat.");
            } catch (DateInvalideException ex) {
                view.afiseazaEroare(ex.getMessage());
            }
        }
    }

    class StergeAbonamentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String nr = obtineNrAbonamentDinView();
                gestiuneClienti.stergeAbonament(nr);
                actualizeazaToateTabelele();
                view.afiseazaMesaj("Succes", "Abonamentul pentru " + nr + " a fost sters.");
            } catch (DateInvalideException ex) {
                view.afiseazaEroare(ex.getMessage());
            }
        }
    }

    class ExportAbonamentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String nr = obtineNrAbonamentDinView();
                Abonament gasit = null;
                for (Abonament ab : gestiuneClienti.getToateAbonamentele()) {
                    if (ab.getNumarInmatriculare().equalsIgnoreCase(nr)) {
                        gasit = ab;
                        break;
                    }
                }
                if (gasit == null) {
                    throw new DateInvalideException("Nu exista abonament pentru numarul " + nr + ".");
                }
                String numeFisier = "abonament_" + gasit.getId() + ".txt";
                managerFisiere.exportaDocument(gasit, numeFisier);
                view.afiseazaMesaj("Export reusit", "Dovada abonamentului a fost salvata in " + numeFisier);
            } catch (DateInvalideException ex) {
                view.afiseazaEroare(ex.getMessage());
            } catch (IOException ex) {
                view.afiseazaEroare("Eroare la scrierea fisierului: " + ex.getMessage());
            }
        }
    }

    private String obtineNrAbonamentDinView() throws DateInvalideException {
        String nr = view.getNrAbonament();
        if (nr.isEmpty()) {
            nr = view.getNrAbonamentSelectat();
        }
        if (nr == null || nr.isEmpty()) {
            throw new DateInvalideException("Introduceti numarul de inmatriculare sau selectati un abonament din tabel.");
        }
        return nr;
    }

    class AdaugaRezervareListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String id = view.getIdRezervare();
                String numeClient = view.getNumeClientRezervare();
                String telefon = view.getTelefonRezervare();
                String nr = view.getNrRezervare();
                TipLoc tip = TipLoc.valueOf(view.getTipLocRezervareSelectat());

                if (id.isEmpty() || numeClient.isEmpty()) {
                    throw new DateInvalideException("Completati ID-ul rezervarii si numele clientului.");
                }

                Client client = new Client(numeClient, telefon);
                Rezervare rezervare = new Rezervare(id, client, nr, tip);
                gestiuneClienti.adaugaRezervare(rezervare);

                view.golesteCampuriRezervare();
                actualizeazaToateTabelele();
                view.afiseazaMesaj("Succes", "Rezervarea " + id + " a fost adaugata in coada de asteptare.");

            } catch (DateInvalideException ex) {
                view.afiseazaEroare(ex.getMessage());
            }
        }
    }

    class AnuleazaRezervareListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String id = view.getIdRezervare();
            if (id.isEmpty()) {
                id = view.getIdRezervareSelectata();
            }
            if (id == null || id.isEmpty()) {
                view.afiseazaEroare("Introduceti ID-ul rezervarii sau selectati o rezervare din tabel.");
                return;
            }

            boolean stearsa = gestiuneClienti.anuleazaRezervare(id);
            if (stearsa) {
                actualizeazaToateTabelele();
                view.afiseazaMesaj("Succes", "Rezervarea " + id + " a fost anulata.");
            } else {
                view.afiseazaEroare("Nu s-a gasit nicio rezervare cu ID-ul " + id + ".");
            }
        }
    }

    class CautaNrListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String nr = view.getCautaNr();
                LocParcare loc = gestiuneClienti.cautaVehicul(gestiuneParcare.getToateLocurile(), nr);
                List<LocParcare> lista = new ArrayList<LocParcare>();
                lista.add(loc);
                view.actualizeazaTabelRezultate(transformaLocuriInRanduri(lista));
            } catch (VehiculInexistentException ex) {
                view.actualizeazaTabelRezultate(new ArrayList<Object[]>());
                view.afiseazaEroare(ex.getMessage());
            }
        }
    }

    class CautaMarcaCuloareListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String marca = view.getCautaMarca();
            String culoare = view.getCautaCuloare();
            List<LocParcare> rezultate = gestiuneClienti.cautaVehicul(gestiuneParcare.getToateLocurile(), marca, culoare);
            view.actualizeazaTabelRezultate(transformaLocuriInRanduri(rezultate));

            if (rezultate.isEmpty()) {
                view.afiseazaMesaj("Cautare", "Nu a fost gasit niciun vehicul care sa corespunda criteriilor.");
            }
        }
    }

    class FiltreazaLocuriListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String etajText = view.getFiltruEtaj();
                Integer etaj = null;
                if (!etajText.isEmpty()) {
                    etaj = Integer.parseInt(etajText);
                }

                String tipText = view.getFiltruTipLoc();
                TipLoc tip = null;
                if (!tipText.equals("TOATE")) {
                    tip = TipLoc.valueOf(tipText);
                }

                String dispText = view.getFiltruDisponibilitate();
                Boolean doarLibere = null;
                if (dispText.equals("DOAR LIBERE")) {
                    doarLibere = true;
                } else if (dispText.equals("DOAR OCUPATE")) {
                    doarLibere = false;
                }

                List<LocParcare> rezultate = gestiuneClienti.filtreazaLocuri(
                        gestiuneParcare.getToateLocurile(), etaj, tip, doarLibere);
                view.actualizeazaTabelRezultate(transformaLocuriInRanduri(rezultate));

            } catch (NumberFormatException nfex) {
                view.afiseazaEroare("Filtrul pentru etaj trebuie sa fie un numar intreg (sau gol pentru toate etajele)!");
            }
        }
    }

    class ActualizeazaStatisticiListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            actualizeazaStatistici();
        }
    }

    class SalveazaFisierListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                managerFisiere.salveazaDate(gestiuneParcare, gestiuneClienti);
                view.afiseazaMesaj("Salvare reusita", "Datele parcarii au fost salvate in fisiere.");
            } catch (IOException ex) {
                view.afiseazaEroare("Eroare la salvarea in fisier: " + ex.getMessage());
            }
        }
    }

    class IncarcaFisierListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                managerFisiere.incarcaDate(gestiuneParcare, gestiuneClienti);
                actualizeazaToateTabelele();
                view.afiseazaMesaj("Incarcare reusita", "Datele au fost incarcate din fisiere.");
            } catch (IOException ex) {
                view.afiseazaEroare("Eroare la incarcarea din fisier: " + ex.getMessage());
            } catch (DateInvalideException ex) {
                view.afiseazaEroare("Fisierul contine date invalide: " + ex.getMessage());
            }
        }
    }

    class ExportChitantaListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String idTichet = view.getIdTichetSelectat();
                if (idTichet == null) {
                    throw new DateInvalideException("Selectati un tichet din tabelul din tab-ul Intrare / Iesire.");
                }

                TichetParcare gasit = null;
                for (TichetParcare t : gestiuneParcare.getIstoricTichete()) {
                    if (t.getIdTichet().equals(idTichet)) {
                        gasit = t;
                        break;
                    }
                }
                if (gasit == null) {
                    throw new DateInvalideException("Tichetul selectat nu a fost gasit.");
                }

                String numeFisier = "chitanta_" + gasit.getIdTichet() + ".txt";
                managerFisiere.exportaDocument(gasit, numeFisier);
                view.afiseazaMesaj("Export reusit", "Chitanta a fost exportata in " + numeFisier);

            } catch (DateInvalideException ex) {
                view.afiseazaEroare(ex.getMessage());
            } catch (IOException ex) {
                view.afiseazaEroare("Eroare la exportul chitantei: " + ex.getMessage());
            }
        }
    }
}