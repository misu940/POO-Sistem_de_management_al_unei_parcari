package main;

import controller.ParcareController;
import exceptions.DateInvalideException;
import exceptions.ParcarePlinaException;
import model.Abonament;
import model.Autoturism;
import model.Client;
import model.LocParcare;
import model.Motocicleta;
import model.Rezervare;
import model.TipLoc;
import model.VehiculElectric;
import service.GestiuneClientiRezervari;
import service.GestiuneParcare;
import service.ManagerFisiere;
import view.ParcareView;

import java.io.File;

public class Main {

    public static void main(String[] args) {
        GestiuneParcare gestiuneParcare = new GestiuneParcare();
        GestiuneClientiRezervari gestiuneClienti = new GestiuneClientiRezervari();
        ManagerFisiere managerFisiere = new ManagerFisiere();

        File fisierLocuri = new File("locuri.txt");
        if (fisierLocuri.exists()) {
            try {
                managerFisiere.incarcaDate(gestiuneParcare, gestiuneClienti);
            } catch (Exception e) {
                System.out.println("Nu s-au putut incarca datele din fisier: " + e.getMessage());
                populeazaDateDemo(gestiuneParcare, gestiuneClienti);
            }
        } else {
            populeazaDateDemo(gestiuneParcare, gestiuneClienti);
        }

        ParcareView view = new ParcareView();
        ParcareController controller = new ParcareController(view, gestiuneParcare, gestiuneClienti, managerFisiere);
        view.setVisible(true);
    }

    private static void populeazaDateDemo(GestiuneParcare gestiuneParcare, GestiuneClientiRezervari gestiuneClienti) {
        try {

            gestiuneParcare.adaugaLoc(new LocParcare("A1", 0, TipLoc.STANDARD));
            gestiuneParcare.adaugaLoc(new LocParcare("A2", 0, TipLoc.STANDARD));
            gestiuneParcare.adaugaLoc(new LocParcare("M1", 0, TipLoc.MOTO));
            gestiuneParcare.adaugaLoc(new LocParcare("E1", 1, TipLoc.ELECTRIC));
            gestiuneParcare.adaugaLoc(new LocParcare("B1", 1, TipLoc.STANDARD));

            gestiuneParcare.parcheazaVehicul(new Autoturism("CJ01ABC", "Dacia", "Alb", "Sedan"));
            gestiuneParcare.parcheazaVehicul(new Motocicleta("CJ99MTO", "Yamaha", "Albastru", 600));
            gestiuneParcare.parcheazaVehicul(new VehiculElectric("B100ELC", "Tesla", "Negru", true));

            Abonament ab1 = new Abonament("AB1", "Ion Popescu", "CJ01ABC", 200.0);
            ab1.achita();
            gestiuneClienti.adaugaAbonament(ab1);

            Client c1 = new Client("Maria Ionescu", "0740123456");
            gestiuneClienti.adaugaRezervare(new Rezervare("RZ1", c1, "CJ22XYZ", TipLoc.ELECTRIC));

        } catch (DateInvalideException ex) {
            System.out.println("Eroare la initializarea datelor demo: " + ex.getMessage());
        } catch (ParcarePlinaException ex) {
            System.out.println("Parcare plina la initializarea demo: " + ex.getMessage());
        }
    }
}