package POO.Practiques.PE802_Joc_RPG;

import java.util.ArrayList;

import static POO.Practiques.PE8_Joc_RPG.joc.*;

public class personatge {
    private static final double factorProbabilitatEsquivar = 100.0 / 30.0;
    private String nom;
    private int edat;
    private String raca;
    public int salut;
    private int salutMax;
    private int mana;
    private int manaMax;
    private int nivellExperiencia;
    private int intelligencia;
    private int forca;
    private int destresa;
    private int constitucio;
    private int saviesa;
    private int carisma;
    private int torpesa;
    arma armaEquipada;
    private ArrayList<arma> inventariArmes;
    private boolean defensant;

    public personatge(String nom, int edat, String raca, int forca, int destresa, int constitucio, int intelligencia,
            int saviesa, int carisma, int torpesa) {
        this.nom = nom;
        this.edat = edat;
        this.raca = raca;
        this.forca = forca;
        this.destresa = destresa;
        this.constitucio = constitucio;
        this.intelligencia = intelligencia;
        this.saviesa = saviesa;
        this.carisma = carisma;
        this.salutMax = constitucio * 50;
        this.salut = salutMax;
        this.manaMax = intelligencia * 30;
        this.mana = manaMax;
        this.nivellExperiencia = 0;
        this.torpesa = torpesa;
        this.inventariArmes = new ArrayList<>();
        this.defensant = false;
        this.armaEquipada = null;
    }

    // ─────────────────────────────────────────────
    // ACCIONS
    // ─────────────────────────────────────────────

    public boolean equiparArma(arma arma) {
        if (arma.esMagica() && this.intelligencia < 10) {
            System.out.println(ROJO + "No pots equipar armes màgiques, no tens prou intel·ligència!" + RESET);
            return false;
        }
        this.armaEquipada = arma;
        return true;
    }

    public int atacar() {
        if (armaEquipada == null || !armaEquipada.esMagica()) {
            int danyArma;
            if (armaEquipada != null) {
                danyArma = armaEquipada.getDany();
            } else {
                danyArma = 0;
            }
            return (int) (forca * (1 + danyArma / 100.0));
        } else {
            return armaEquipada.getDany() * intelligencia / 100;
        }
    }

    public void regenerarVida() {
        setSalut(this.salut + this.constitucio * 3);
    }

    public void regenerarMana() {
        setMana(this.mana + this.intelligencia * 2);
    }

    public boolean esquivar() {
        double probabilitat = (destresa - 5) * factorProbabilitatEsquivar;
        probabilitat = Math.max(0, Math.min(100, probabilitat));
        int aleatori = (int) (Math.random() * 100) + 1;
        return aleatori <= probabilitat;
    }

    // mètode extra: mostrar resum breu en combat
    public String resumCombat() {
        String armaStr;
        if (armaEquipada != null) {
            armaStr = armaEquipada.getNom();
        } else {
            armaStr = "sense arma";
        }
        String estatDefensa;
        if (defensant) {
            estatDefensa = " [DEFENSANT]";
        } else {
            estatDefensa = "";
        }
        return nom + " | HP: " + salut + "/" + salutMax + " | Mana: " + mana + "/" + manaMax + " | Arma: " + armaStr + estatDefensa;
    }

    // ─────────────────────────────────────────────
    // GETTERS
    // ─────────────────────────────────────────────

    public String getNom() {
        return nom;
    }

    public int getEdat() {
        return edat;
    }

    public String getRaca() {
        return raca;
    }

    public int getSalut() {
        return salut;
    }

    public int getSalutMax() {
        return salutMax;
    }

    public int getMana() {
        return mana;
    }

    public int getManaMax() {
        return manaMax;
    }

    public int getForca() {
        return forca;
    }

    public int getDestresa() {
        return destresa;
    }

    public int getConstitucio() {
        return constitucio;
    }

    public int getIntelligencia() {
        return intelligencia;
    }

    public int getSaviesa() {
        return saviesa;
    }

    public int getCarisma() {
        return carisma;
    }

    public int getTorpesa() {
        return torpesa;
    }

    public int getNivellExperiencia() {
        return nivellExperiencia;
    }

    public arma getArmaEquipada() {
        return armaEquipada;
    }

    public ArrayList<arma> getInventariArmes() {
        return inventariArmes;
    }

    public boolean isDefensant() {
        return defensant;
    }

    // ─────────────────────────────────────────────
    // SETTERS
    // ─────────────────────────────────────────────

    public void setSalut(int salut) {
        this.salut = Math.max(0, Math.min(salut, this.salutMax));
    }

    public void setMana(int mana) {
        this.mana = Math.max(0, Math.min(mana, this.manaMax));
    }

    public void setDefensant(boolean defensant) {
        this.defensant = defensant;
    }

    public void setForca(int forca) {
        this.forca = forca;
    }

    public void setDestresa(int destresa) {
        this.destresa = destresa;
    }

    public void setConstitucio(int constitucio) {
        this.constitucio = constitucio;
        this.salutMax = constitucio * 50;
        setSalut(this.salut);
    }

    public void setIntelligencia(int intelligencia) {
        this.intelligencia = intelligencia;
        this.manaMax = intelligencia * 30;
        setMana(this.mana);
    }

    public void setSaviesa(int saviesa) {
        this.saviesa = saviesa;
    }

    public void setCarisma(int carisma) {
        this.carisma = carisma;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setEdat(int edat) {
        this.edat = edat;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public void setTorpesa(int torpesa) {
        this.torpesa = torpesa;
    }

    public void afegirArma(arma arma) {
        if (arma != null) {
            this.inventariArmes.add(arma);
        }
    }

    @Override
    public String toString() {
        String nomArmaEquipada;
        if (armaEquipada != null) {
            nomArmaEquipada = armaEquipada.getNom();
        } else {
            nomArmaEquipada = "null";
        }
        return "Personatge{nom='" + nom + "', edat=" + edat + ", raca='" + raca + "', salut=" + salut + "/" + salutMax
                + ", mana=" + mana + "/" + manaMax + ", forca=" + forca + ", destresa=" + destresa + ", constitucio="
                + constitucio + ", intelligencia=" + intelligencia
                + ", saviesa=" + saviesa + ", carisma=" + carisma + ", torpesa=" + torpesa + ", armaEquipada="
                + nomArmaEquipada
                + ", inventariArmes=" + inventariArmes + ", defensant=" + defensant + "}";
    }
}
