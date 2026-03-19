package POO.Practiques.PE802_Joc_RPG;

import java.util.Scanner;

public class raca extends personatge {

    // ─────────────────────────────────────────────
    // COLORS
    // ─────────────────────────────────────────────
    public static final String RESET    = "\u001B[0m";
    public static final String ROJO     = "\u001B[31m";
    public static final String VERDE    = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL     = "\u001B[34m";
    public static final String MORADO   = "\u001B[35m";
    public static final String CIAN     = "\u001B[36m";
    public static final String BLANCO   = "\u001B[37m";

    private final Scanner scanner = new Scanner(System.in);

    public raca(String nom, int edat, int forca, int destresa, int constitucio,
                int intelligencia, int saviesa, int carisma, int torpesa, String racaInicial) {
        super(nom, edat, forca, destresa, constitucio, intelligencia, saviesa, carisma, torpesa);
        setRaca(racaInicial);
    }

    // ─────────────────────────────────────────────
    // LECTURA I APLICACIÓ DE RAÇA
    // ─────────────────────────────────────────────

    public String llegirRaca() {
        String racaTriada = "";
        boolean valid = false;
        while (!valid) {
            System.out.print(AMARILLO + "Introdueix la raça (humans, elfs, orcs, nans): " + RESET);
            racaTriada = scanner.nextLine().trim().toLowerCase();
            if (racaValida(racaTriada)) {
                setRaca(racaTriada);
                switch (racaTriada) {
                    case "humans": {
                        statsHumanes();
                        break;
                    }
                    case "elfs": {
                        statsElfs();
                        break;
                    }
                    case "orcs": {
                        statsOrcs();
                        break;
                    }
                    case "nans": {
                        statsNan();
                        break;
                    }
                    default: {
                        break;
                    }
                }
                valid = true; 
            } else {
                System.out.println(ROJO + "Raça no vàlida. Tria entre: humans, elfs, orcs, nans." + RESET);
            }
        }
        return racaTriada;
    }

    public boolean racaValida(String raca) {
        return raca.equals("humans") || raca.equals("elfs") || raca.equals("orcs") || raca.equals("nans");
    }

    // ─────────────────────────────────────────────
    // STATS PER RAÇA
    // ─────────────────────────────────────────────

    public void statsHumanes() {
        setForca(getForca() + 1);
        setDestresa(getDestresa() + 1);
        setCarisma(getCarisma() + 1);
        setConstitucio(getConstitucio() + 1);
        setIntelligencia(getIntelligencia() + 1);
        setMana(getMana() + 1);
        setNivellExperiencia(getNivellExperiencia() + 1);
        setTorpesa(getTorpesa() - 1);
        setSalut(getSalutMax() + 1);
        setSaviesa(getSaviesa() + 1);
    }

    public void statsElfs() {
        setDestresa(getDestresa() + 2);
        setIntelligencia(getIntelligencia() + 2);
    }

    public void statsOrcs() {
        setForca(getForca() + 3);
        setConstitucio(getConstitucio() + 1);
        if (getArmaEquipada() != null) {
            arma ar = getArmaEquipada();
            ar.setDany((int) (ar.getDany() * 1.10));
        }
    }

    public void statsNan() {
        setConstitucio(getConstitucio() + 4);
        setDestresa(getDestresa() - 1);
    }
}