package view;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ParcareView extends JFrame {

    private JButton btnSalveazaFisier;
    private JButton btnIncarcaFisier;
    private JButton btnExportChitanta;

    private JTextField txtNrIntrare;
    private JTextField txtMarcaIntrare;
    private JTextField txtCuloareIntrare;
    private JComboBox<String> cmbTipVehicul;
    private JTextField txtDetaliuVehicul;
    private JCheckBox chkNecesitaIncarcare;
    private JTextField txtCodLocIntrare;
    private JButton btnParcheaza;

    private JTextField txtNrIesire;
    private JTextField txtOreStationate;
    private JButton btnElibereaza;

    private DefaultTableModel modelTichete;
    private JTable tblTichete;

    private JTextField txtCodLoc;
    private JTextField txtEtajLoc;
    private JComboBox<String> cmbTipLoc;
    private JButton btnAdaugaLoc;
    private JButton btnModificaTipLoc;
    private JButton btnStergeLoc;

    private DefaultTableModel modelLocuri;
    private JTable tblLocuri;

    private JTextField txtIdAbonament;
    private JTextField txtTitularAbonament;
    private JTextField txtNrAbonament;
    private JTextField txtTarifAbonament;
    private JButton btnAdaugaAbonament;
    private JButton btnActiveazaAbonament;
    private JButton btnDezactiveazaAbonament;
    private JButton btnStergeAbonament;
    private JButton btnExportAbonament;

    private DefaultTableModel modelAbonamente;
    private JTable tblAbonamente;

    private JTextField txtIdRezervare;
    private JTextField txtNumeClientRezervare;
    private JTextField txtTelefonRezervare;
    private JTextField txtNrRezervare;
    private JComboBox<String> cmbTipLocRezervare;
    private JButton btnAdaugaRezervare;
    private JButton btnAnuleazaRezervare;

    private DefaultTableModel modelRezervari;
    private JTable tblRezervari;

    private JTextField txtCautaNr;
    private JButton btnCautaNr;
    private JTextField txtCautaMarca;
    private JTextField txtCautaCuloare;
    private JButton btnCautaMarcaCuloare;

    private JTextField txtFiltruEtaj;
    private JComboBox<String> cmbFiltruTipLoc;
    private JComboBox<String> cmbFiltruDisponibilitate;
    private JButton btnFiltreazaLocuri;

    private DefaultTableModel modelRezultate;
    private JTable tblRezultate;

    private JButton btnActualizeazaStatistici;
    private JTextArea txtStatistici;

    public ParcareView() {
        this.setTitle("Sistem de Management al Parcarii");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1000, 700);
        this.setLayout(new BorderLayout());

        this.add(creeazaBaraSus(), BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Intrare / Iesire", creeazaTabIntrareIesire());
        tabbedPane.addTab("Gestionare Locuri", creeazaTabLocuri());
        tabbedPane.addTab("Abonamente & Rezervari", creeazaTabAbonamenteRezervari());
        tabbedPane.addTab("Cautare & Statistici", creeazaTabCautareStatistici());

        this.add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel creeazaBaraSus() {
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());

        btnSalveazaFisier = new JButton("Salveaza fisier");
        btnIncarcaFisier = new JButton("Incarca fisier");
        btnExportChitanta = new JButton("Export chitanta .txt");

        topPanel.add(new JLabel("Management Parcare   |   "));
        topPanel.add(btnSalveazaFisier);
        topPanel.add(btnIncarcaFisier);
        topPanel.add(btnExportChitanta);

        return topPanel;
    }

    private JPanel creeazaTabIntrareIesire() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        JPanel pIntrare = new JPanel();
        pIntrare.setLayout(new GridLayout(8, 2));

        txtNrIntrare = new JTextField(12);
        txtMarcaIntrare = new JTextField(12);
        txtCuloareIntrare = new JTextField(12);
        cmbTipVehicul = new JComboBox<>(new String[]{"Autoturism", "Motocicleta", "VehiculElectric"});
        txtDetaliuVehicul = new JTextField(12);
        chkNecesitaIncarcare = new JCheckBox("Necesita incarcare");
        txtCodLocIntrare = new JTextField(12);
        btnParcheaza = new JButton("Parcheaza Vehicul");

        pIntrare.add(new JLabel("Nr. inmatriculare:"));
        pIntrare.add(txtNrIntrare);
        pIntrare.add(new JLabel("Marca:"));
        pIntrare.add(txtMarcaIntrare);
        pIntrare.add(new JLabel("Culoare:"));
        pIntrare.add(txtCuloareIntrare);
        pIntrare.add(new JLabel("Tip vehicul:"));
        pIntrare.add(cmbTipVehicul);
        pIntrare.add(new JLabel("Caroserie / CC:"));
        pIntrare.add(txtDetaliuVehicul);
        pIntrare.add(new JLabel("Optiune electric:"));
        pIntrare.add(chkNecesitaIncarcare);
        pIntrare.add(new JLabel("Cod loc (optional):"));
        pIntrare.add(txtCodLocIntrare);
        pIntrare.add(new JLabel(""));
        pIntrare.add(btnParcheaza);

        JPanel pIesireForm = new JPanel();
        pIesireForm.setLayout(new GridLayout(3, 2));

        txtNrIesire = new JTextField(12);
        txtOreStationate = new JTextField(12);
        btnElibereaza = new JButton("Elibereaza Loc");

        pIesireForm.add(new JLabel("Nr. inmatriculare:"));
        pIesireForm.add(txtNrIesire);
        pIesireForm.add(new JLabel("Ore stationate:"));
        pIesireForm.add(txtOreStationate);
        pIesireForm.add(new JLabel(""));
        pIesireForm.add(btnElibereaza);

        JPanel pIesire = new JPanel();
        pIesire.setLayout(new BorderLayout());
        pIesire.add(new JLabel("Iesire Vehicul & Plata"), BorderLayout.NORTH);
        pIesire.add(pIesireForm, BorderLayout.CENTER);

        JPanel pIntrareContainer = new JPanel();
        pIntrareContainer.setLayout(new BorderLayout());
        pIntrareContainer.add(new JLabel("Intrare Vehicul"), BorderLayout.NORTH);
        pIntrareContainer.add(pIntrare, BorderLayout.CENTER);

        JPanel formulare = new JPanel();
        formulare.setLayout(new GridLayout(1, 2));
        formulare.add(pIntrareContainer);
        formulare.add(pIesire);

        String[] coloaneTichete = {"ID Tichet", "Nr. Inmatriculare", "Tip Vehicul", "Cod Loc", "Ore", "Cost (RON)", "Platit"};
        modelTichete = new DefaultTableModel(coloaneTichete, 0);
        tblTichete = new JTable(modelTichete);

        panel.add(formulare, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblTichete), BorderLayout.CENTER);
        return panel;
    }

    private JPanel creeazaTabLocuri() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new FlowLayout());

        txtCodLoc = new JTextField(8);
        txtEtajLoc = new JTextField(5);
        cmbTipLoc = new JComboBox<>(new String[]{"STANDARD", "MOTO", "ELECTRIC"});
        btnAdaugaLoc = new JButton("Adauga Loc");
        btnModificaTipLoc = new JButton("Modifica Tip");
        btnStergeLoc = new JButton("Sterge Loc");

        formPanel.add(new JLabel("Cod loc:"));
        formPanel.add(txtCodLoc);
        formPanel.add(new JLabel("Etaj:"));
        formPanel.add(txtEtajLoc);
        formPanel.add(new JLabel("Tip:"));
        formPanel.add(cmbTipLoc);
        formPanel.add(btnAdaugaLoc);
        formPanel.add(btnModificaTipLoc);
        formPanel.add(btnStergeLoc);

        String[] coloaneLocuri = {"Cod Loc", "Etaj", "Tip Loc", "Status", "Vehicul Curent"};
        modelLocuri = new DefaultTableModel(coloaneLocuri, 0);
        tblLocuri = new JTable(modelLocuri);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblLocuri), BorderLayout.CENTER);
        return panel;
    }

    private JPanel creeazaTabAbonamenteRezervari() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 1));

        JPanel pAbonamente = new JPanel();
        pAbonamente.setLayout(new BorderLayout());

        JPanel formAb = new JPanel();
        formAb.setLayout(new FlowLayout());
        txtIdAbonament = new JTextField(6);
        txtTitularAbonament = new JTextField(10);
        txtNrAbonament = new JTextField(9);
        txtTarifAbonament = new JTextField(6);

        btnAdaugaAbonament = new JButton("Adauga");
        btnActiveazaAbonament = new JButton("Activeaza");
        btnDezactiveazaAbonament = new JButton("Dezactiveaza");
        btnStergeAbonament = new JButton("Sterge");
        btnExportAbonament = new JButton("Export .txt");

        formAb.add(new JLabel("ID:"));
        formAb.add(txtIdAbonament);
        formAb.add(new JLabel("Titular:"));
        formAb.add(txtTitularAbonament);
        formAb.add(new JLabel("Nr. auto:"));
        formAb.add(txtNrAbonament);
        formAb.add(new JLabel("Tarif:"));
        formAb.add(txtTarifAbonament);
        formAb.add(btnAdaugaAbonament);
        formAb.add(btnActiveazaAbonament);
        formAb.add(btnDezactiveazaAbonament);
        formAb.add(btnStergeAbonament);
        formAb.add(btnExportAbonament);

        String[] coloaneAb = {"ID", "Titular", "Nr. Inmatriculare", "Tarif Lunar", "Activ", "Platit"};
        modelAbonamente = new DefaultTableModel(coloaneAb, 0);
        tblAbonamente = new JTable(modelAbonamente);

        pAbonamente.add(formAb, BorderLayout.NORTH);
        pAbonamente.add(new JScrollPane(tblAbonamente), BorderLayout.CENTER);
        JPanel pRezervari = new JPanel();
        pRezervari.setLayout(new BorderLayout());

        JPanel formRez = new JPanel();
        formRez.setLayout(new FlowLayout());
        txtIdRezervare = new JTextField(6);
        txtNumeClientRezervare = new JTextField(10);
        txtTelefonRezervare = new JTextField(9);
        txtNrRezervare = new JTextField(9);
        cmbTipLocRezervare = new JComboBox<>(new String[]{"STANDARD", "MOTO", "ELECTRIC"});

        btnAdaugaRezervare = new JButton("Adauga in Coada");
        btnAnuleazaRezervare = new JButton("Anuleaza");

        formRez.add(new JLabel("ID:"));
        formRez.add(txtIdRezervare);
        formRez.add(new JLabel("Client:"));
        formRez.add(txtNumeClientRezervare);
        formRez.add(new JLabel("Telefon:"));
        formRez.add(txtTelefonRezervare);
        formRez.add(new JLabel("Nr. auto:"));
        formRez.add(txtNrRezervare);
        formRez.add(new JLabel("Tip loc:"));
        formRez.add(cmbTipLocRezervare);
        formRez.add(btnAdaugaRezervare);
        formRez.add(btnAnuleazaRezervare);

        String[] coloaneRez = {"ID", "Client", "Nr. Inmatriculare", "Tip Loc Dorit", "Moment Solicitare"};
        modelRezervari = new DefaultTableModel(coloaneRez, 0);
        tblRezervari = new JTable(modelRezervari);

        pRezervari.add(formRez, BorderLayout.NORTH);
        pRezervari.add(new JScrollPane(tblRezervari), BorderLayout.CENTER);

        panel.add(pAbonamente);
        panel.add(pRezervari);
        return panel;
    }

    private JPanel creeazaTabCautareStatistici() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JPanel topControls = new JPanel();
        topControls.setLayout(new BoxLayout(topControls, BoxLayout.Y_AXIS));

        JPanel pCautare = new JPanel();
        pCautare.setLayout(new FlowLayout());
        txtCautaNr = new JTextField(10);
        btnCautaNr = new JButton("Cauta dupa Nr.");
        txtCautaMarca = new JTextField(10);
        txtCautaCuloare = new JTextField(10);
        btnCautaMarcaCuloare = new JButton("Cauta Marca & Culoare");

        pCautare.add(new JLabel("Nr. inmatriculare:"));
        pCautare.add(txtCautaNr);
        pCautare.add(btnCautaNr);
        pCautare.add(new JLabel("   |   Marca:"));
        pCautare.add(txtCautaMarca);
        pCautare.add(new JLabel("Culoare:"));
        pCautare.add(txtCautaCuloare);
        pCautare.add(btnCautaMarcaCuloare);

        JPanel pFiltrare = new JPanel();
        pFiltrare.setLayout(new FlowLayout());
        txtFiltruEtaj = new JTextField(5);
        cmbFiltruTipLoc = new JComboBox<>(new String[]{"TOATE", "STANDARD", "MOTO", "ELECTRIC"});
        cmbFiltruDisponibilitate = new JComboBox<>(new String[]{"TOATE", "DOAR LIBERE", "DOAR OCUPATE"});
        btnFiltreazaLocuri = new JButton("Filtreaza Locuri");

        pFiltrare.add(new JLabel("Etaj:"));
        pFiltrare.add(txtFiltruEtaj);
        pFiltrare.add(new JLabel("Tip loc:"));
        pFiltrare.add(cmbFiltruTipLoc);
        pFiltrare.add(new JLabel("Disponibilitate:"));
        pFiltrare.add(cmbFiltruDisponibilitate);
        pFiltrare.add(btnFiltreazaLocuri);

        topControls.add(pCautare);
        topControls.add(pFiltrare);

        String[] coloaneRezultate = {"Cod Loc", "Etaj", "Tip Loc", "Status", "Vehicul"};
        modelRezultate = new DefaultTableModel(coloaneRezultate, 0);
        tblRezultate = new JTable(modelRezultate);

        JPanel pStatistici = new JPanel();
        pStatistici.setLayout(new BorderLayout());
        btnActualizeazaStatistici = new JButton("Actualizeaza Statistici");
        txtStatistici = new JTextArea(15, 28);
        txtStatistici.setEditable(false);

        pStatistici.add(btnActualizeazaStatistici, BorderLayout.NORTH);
        pStatistici.add(new JScrollPane(txtStatistici), BorderLayout.CENTER);

        panel.add(topControls, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblRezultate), BorderLayout.CENTER);
        panel.add(pStatistici, BorderLayout.EAST);
        return panel;
    }

    public String getNrIntrare() { return txtNrIntrare.getText().trim(); }
    public String getMarcaIntrare() { return txtMarcaIntrare.getText().trim(); }
    public String getCuloareIntrare() { return txtCuloareIntrare.getText().trim(); }
    public String getTipVehiculSelectat() { return (String) cmbTipVehicul.getSelectedItem(); }
    public String getDetaliuVehicul() { return txtDetaliuVehicul.getText().trim(); }
    public boolean isNecesitaIncarcare() { return chkNecesitaIncarcare.isSelected(); }
    public String getCodLocIntrare() { return txtCodLocIntrare.getText().trim(); }

    public String getNrIesire() { return txtNrIesire.getText().trim(); }
    public String getOreStationate() { return txtOreStationate.getText().trim(); }

    public String getCodLoc() { return txtCodLoc.getText().trim(); }
    public String getEtajLoc() { return txtEtajLoc.getText().trim(); }
    public String getTipLocSelectat() { return (String) cmbTipLoc.getSelectedItem(); }

    public String getIdAbonament() { return txtIdAbonament.getText().trim(); }
    public String getTitularAbonament() { return txtTitularAbonament.getText().trim(); }
    public String getNrAbonament() { return txtNrAbonament.getText().trim(); }
    public String getTarifAbonament() { return txtTarifAbonament.getText().trim(); }

    public String getIdRezervare() { return txtIdRezervare.getText().trim(); }
    public String getNumeClientRezervare() { return txtNumeClientRezervare.getText().trim(); }
    public String getTelefonRezervare() { return txtTelefonRezervare.getText().trim(); }
    public String getNrRezervare() { return txtNrRezervare.getText().trim(); }
    public String getTipLocRezervareSelectat() { return (String) cmbTipLocRezervare.getSelectedItem(); }

    public String getCautaNr() { return txtCautaNr.getText().trim(); }
    public String getCautaMarca() { return txtCautaMarca.getText().trim(); }
    public String getCautaCuloare() { return txtCautaCuloare.getText().trim(); }
    public String getFiltruEtaj() { return txtFiltruEtaj.getText().trim(); }
    public String getFiltruTipLoc() { return (String) cmbFiltruTipLoc.getSelectedItem(); }
    public String getFiltruDisponibilitate() { return (String) cmbFiltruDisponibilitate.getSelectedItem(); }

    public String getIdTichetSelectat() { return getValoareSelectata(tblTichete, 0); }
    public String getCodLocSelectat() { return getValoareSelectata(tblLocuri, 0); }
    public String getNrAbonamentSelectat() { return getValoareSelectata(tblAbonamente, 2); }
    public String getIdRezervareSelectata() { return getValoareSelectata(tblRezervari, 0); }

    private String getValoareSelectata(JTable tabel, int coloana) {
        int rand = tabel.getSelectedRow();
        if (rand == -1) {
            return null;
        }
        Object val = tabel.getValueAt(rand, coloana);
        if (val == null) {
            return null;
        }
        return val.toString();
    }

    public void addSalveazaFisierListener(ActionListener l) { btnSalveazaFisier.addActionListener(l); }
    public void addIncarcaFisierListener(ActionListener l) { btnIncarcaFisier.addActionListener(l); }
    public void addExportChitantaListener(ActionListener l) { btnExportChitanta.addActionListener(l); }

    public void addParcheazaListener(ActionListener l) { btnParcheaza.addActionListener(l); }
    public void addElibereazaListener(ActionListener l) { btnElibereaza.addActionListener(l); }

    public void addAdaugaLocListener(ActionListener l) { btnAdaugaLoc.addActionListener(l); }
    public void addModificaTipLocListener(ActionListener l) { btnModificaTipLoc.addActionListener(l); }
    public void addStergeLocListener(ActionListener l) { btnStergeLoc.addActionListener(l); }

    public void addAdaugaAbonamentListener(ActionListener l) { btnAdaugaAbonament.addActionListener(l); }
    public void addActiveazaAbonamentListener(ActionListener l) { btnActiveazaAbonament.addActionListener(l); }
    public void addDezactiveazaAbonamentListener(ActionListener l) { btnDezactiveazaAbonament.addActionListener(l); }
    public void addStergeAbonamentListener(ActionListener l) { btnStergeAbonament.addActionListener(l); }
    public void addExportAbonamentListener(ActionListener l) { btnExportAbonament.addActionListener(l); }

    public void addAdaugaRezervareListener(ActionListener l) { btnAdaugaRezervare.addActionListener(l); }
    public void addAnuleazaRezervareListener(ActionListener l) { btnAnuleazaRezervare.addActionListener(l); }

    public void addCautaNrListener(ActionListener l) { btnCautaNr.addActionListener(l); }
    public void addCautaMarcaCuloareListener(ActionListener l) { btnCautaMarcaCuloare.addActionListener(l); }
    public void addFiltreazaLocuriListener(ActionListener l) { btnFiltreazaLocuri.addActionListener(l); }
    public void addActualizeazaStatisticiListener(ActionListener l) { btnActualizeazaStatistici.addActionListener(l); }

    public void actualizeazaTabelTichete(List<Object[]> randuri) { repopuleazaTabel(modelTichete, randuri); }
    public void actualizeazaTabelLocuri(List<Object[]> randuri) { repopuleazaTabel(modelLocuri, randuri); }
    public void actualizeazaTabelAbonamente(List<Object[]> randuri) { repopuleazaTabel(modelAbonamente, randuri); }
    public void actualizeazaTabelRezervari(List<Object[]> randuri) { repopuleazaTabel(modelRezervari, randuri); }
    public void actualizeazaTabelRezultate(List<Object[]> randuri) { repopuleazaTabel(modelRezultate, randuri); }

    public void seteazaTextStatistici(String text) {
        txtStatistici.setText(text);
    }

    private void repopuleazaTabel(DefaultTableModel model, List<Object[]> randuri) {
        model.setRowCount(0);
        if (randuri != null) {
            for (Object[] rand : randuri) {
                model.addRow(rand);
            }
        }
    }

    public void golesteCampuriIntrare() {
        txtNrIntrare.setText("");
        txtMarcaIntrare.setText("");
        txtCuloareIntrare.setText("");
        txtDetaliuVehicul.setText("");
        chkNecesitaIncarcare.setSelected(false);
        txtCodLocIntrare.setText("");
    }

    public void golesteCampuriIesire() {
        txtNrIesire.setText("");
        txtOreStationate.setText("");
    }

    public void golesteCampuriLoc() {
        txtCodLoc.setText("");
        txtEtajLoc.setText("");
    }

    public void golesteCampuriAbonament() {
        txtIdAbonament.setText("");
        txtTitularAbonament.setText("");
        txtNrAbonament.setText("");
        txtTarifAbonament.setText("");
    }

    public void golesteCampuriRezervare() {
        txtIdRezervare.setText("");
        txtNumeClientRezervare.setText("");
        txtTelefonRezervare.setText("");
        txtNrRezervare.setText("");
    }

    public void afiseazaMesaj(String titlu, String mesaj) {
        JOptionPane.showMessageDialog(this, mesaj, titlu, JOptionPane.INFORMATION_MESSAGE);
    }

    public void afiseazaEroare(String mesaj) {
        JOptionPane.showMessageDialog(this, mesaj, "Eroare", JOptionPane.ERROR_MESSAGE);
    }
}