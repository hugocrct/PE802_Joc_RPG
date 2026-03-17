package POO.Practiques.PE8_Joc_RPG;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class joc {

    // ─────────────────────────────────────────────
    // COLORS
    // ─────────────────────────────────────────────
    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String MORADO = "\u001B[35m";
    public static final String CIAN = "\u001B[36m";
    public static final String BLANCO = "\u001B[37m";

    private final Scanner scanner = new Scanner(System.in);
    private final ArrayList<arma> armesBase = crearArmesBase();

    public static void main(String[] args) {
        new joc().iniciar();
    }

    private void iniciar() {
        bucleMenuPrincipal(new ArrayList<>());
    }

    // ─────────────────────────────────────────────
    // MENÚ PRINCIPAL
    // ─────────────────────────────────────────────

    private void bucleMenuPrincipal(ArrayList<personatge> personatges) {
        boolean sortir = false;

        while (!sortir) {
            mostrarMenu();
            int opcio = llegirOpcio();

            switch (opcio) {
                case 1 -> crearPersonatgesManual(personatges);
                case 2 -> crearPersonatgesAutomatic(personatges);
                case 3 -> llistarPersonatges(personatges);
                case 4 -> iniciarCombat(personatges);
                case 5 -> {
                    System.out.println(AMARILLO + "Sortint del joc..." + RESET);
                    sortir = true;
                }
                default -> System.out.println(ROJO + "Valor fora de rang, torna a provar-ho!" + RESET);
            }
        }
    }

    private void mostrarMenu() {
        System.out.println(VERDE + "\nQue vols fer?" + RESET);
        System.out.println(CIAN + "1) Crear personatge (Manual)" + RESET);
        System.out.println(CIAN + "2) Crear personatge (Automàtic)" + RESET);
        System.out.println(CIAN + "3) Llistar personatges creats" + RESET);
        System.out.println(CIAN + "4) Jugar Combat 1vs1" + RESET);
        System.out.println(CIAN + "5) Sortir" + RESET);
        System.out.print(AMARILLO + "Introdueix el valor: " + RESET);
    }

    private int llegirOpcio() {
        try {
            int opcio = scanner.nextInt();
            scanner.nextLine();
            return opcio;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            entradaInvalida();
            return -1;
        }
    }

    // ─────────────────────────────────────────────
    // CREACIÓ DE PERSONATGES
    // ─────────────────────────────────────────────

    private void crearPersonatgesManual(ArrayList<personatge> personatges) {
        System.out.println(AZUL + "Inicialitzant creacio manual..." + RESET);
        int numero = personatges.size() + 1;
        System.out.println(AMARILLO + "Creant Jugador " + numero + RESET);
        crearJugadorManual(personatges);
    }

    private void crearPersonatgesAutomatic(ArrayList<personatge> personatges) {
        System.out.println(AZUL + "Inicialitzant creacio automatica..." + RESET);
        int numero = personatges.size() + 1;
        System.out.println(AMARILLO + "Creant Jugador " + numero + RESET);
        String nom = llegirNom();
        int edat = llegirEdat();
        String raca = llegirRaca();
        int[] stats = generarStatsAleatoris();
        int torpesa = generarTorpesaAleatoria();
        personatge nou = new personatge(nom, edat, raca,
                stats[0], stats[1], stats[2], stats[3], stats[4], stats[5], torpesa);
        omplirInventariAutomatic(nou);
        personatges.add(nou);
        System.out.println(VERDE + "Personatge creat automaticament!" + RESET);
    }

    private void crearJugadorManual(ArrayList<personatge> personatges) {
        String nom = llegirNom();
        int edat = llegirEdat();
        String raca = llegirRaca();
        int[] stats = llegirStats();
        int torpesa = llegirTorpesa();

        personatge nou = new personatge(nom, edat, raca,
                stats[0], stats[1], stats[2], stats[3], stats[4], stats[5], torpesa);
        omplirInventari(nou);
        personatges.add(nou);
        System.out.println(VERDE + "Personatge creat correctament!" + RESET);
    }

    // ─────────────────────────────────────────────
    // LECTURA DE DADES DEL JUGADOR
    // ─────────────────────────────────────────────

    private String llegirNom() {
        System.out.print(AMARILLO + "Introdueix el nom del jugador: " + RESET);
        String nom = "";
        boolean valid = false;
        while (!valid) {
            try {
                nom = scanner.nextLine().trim();
                if (esNomValid(nom)) {
                    valid = true;
                } else {
                    System.out.print(ROJO + "El nom no pot estar buit ni ser numeric: " + RESET);
                }
            } catch (InputMismatchException e) {
                entradaInvalida();
                scanner.nextLine();
            }
        }
        return nom;
    }

    private int llegirEdat() {
        System.out.print(AMARILLO + "Introdueix l'edat del jugador: " + RESET);
        int edat = 0;
        boolean valid = false;
        while (!valid) {
            try {
                edat = scanner.nextInt();
                scanner.nextLine();
                if (edat > 0) {
                    valid = true;
                } else {
                    System.out.print(ROJO + "L'edat ha de ser positiva: " + RESET);
                }
            } catch (InputMismatchException e) {
                entradaInvalida();
                scanner.nextLine();
            }
        }
        return edat;
    }

    private String llegirRaca() {
        String raca = "";
        boolean valid = false;
        while (!valid) {
            System.out.print(AMARILLO + "Introdueix la raça (humans, elfs, orcs, nans): " + RESET);
            raca = scanner.nextLine().trim().toLowerCase();
            if (racaValida(raca)) {
                valid = true;
            } else {
                System.out.println(ROJO + "Raça no vàlida." + RESET);
            }
        }
        return raca;
    }

    private boolean racaValida(String raca) {
        return raca.equals("humans") || raca.equals("elfs")
                || raca.equals("orcs") || raca.equals("nans");
    }

    private boolean esNomValid(String nom) {
        if (nom.isEmpty()) {
            return false;
        }
        boolean totsDigits = true;
        for (int i = 0; i < nom.length(); i++) {
            if (!Character.isDigit(nom.charAt(i))) {
                totsDigits = false;
                break;
            }
        }
        return !totsDigits;
    }

    private int[] llegirStats() {
        int[] stats = new int[6];
        String[] noms = { "Forca", "Destresa", "Constitucio", "Intelligencia", "Saviesa", "Carisma" };
        boolean puntsCorrectes = false;

        while (!puntsCorrectes) {
            System.out.println(AZUL + "Tens 60 punts per repartir (minim 5, maxim 20 per caracteristica)." + RESET);
            for (int i = 0; i < 6; i++) {
                stats[i] = demanarCaracteristica(noms[i], 5, 20);
            }
            int suma = 0;
            for (int i = 0; i < 6; i++) {
                suma += stats[i];
            }

            if (suma == 60) {
                puntsCorrectes = true;
            } else {
                System.out.println(
                        ROJO + "ERROR: La suma es " + suma + ". Ha de ser exactament 60. Torna a comencar." + RESET);
            }
        }
        return stats;
    }

    private int llegirTorpesa() {
        System.out.println(AZUL + "Atribut extra: Torpesa (0-10)." + RESET);
        return demanarCaracteristica("Torpesa", 0, 10);
    }

    private int demanarCaracteristica(String nom, int min, int max) {
        int valor = min;
        boolean valid = false;
        while (!valid) {
            System.out.print(AMARILLO + nom + " (" + min + "-" + max + "): " + RESET);
            try {
                valor = scanner.nextInt();
                scanner.nextLine();
                if (valor >= min && valor <= max) {
                    valid = true;
                } else {
                    System.out.println(ROJO + "El valor ha d'estar entre " + min + " i " + max + "." + RESET);
                }
            } catch (InputMismatchException e) {
                entradaInvalida();
                scanner.nextLine();
            }
        }
        return valor;
    }
    // ─────────────────────────────────────────────
    // LLISTAT I COMBAT
    // ─────────────────────────────────────────────

    private void llistarPersonatges(ArrayList<personatge> personatges) {
        System.out.println(VERDE + "Llistant personatges creats..." + RESET);
        if (personatges.isEmpty()) {
            System.out.println(ROJO + "Encara no has creat cap personatge!" + RESET);
            return;
        }
        for (int i = 0; i < personatges.size(); i++) {
            System.out.println(AZUL + "| Jugador " + (i + 1) + " |" + RESET);
            System.out.println(personatges.get(i));
        }
    }

    private void iniciarCombat(ArrayList<personatge> personatges) {
        if (personatges.size() < 2) {
            System.out.println(ROJO + "Necessites crear almenys dos personatges abans de combatre!" + RESET);
            return;
        }
        System.out.println(VERDE + "Inicialitzant PVP..." + RESET);
        mostrarPersonatgesPerSeleccio(personatges);
        int idx1 = demanarCaracteristica("Tria el jugador 1", 1, personatges.size()) - 1;
        int idx2 = demanarCaracteristica("Tria el jugador 2", 1, personatges.size()) - 1;
        while (idx2 == idx1) {
            System.out.println(ROJO + "No pots triar el mateix personatge. Torna a triar." + RESET);
            idx2 = demanarCaracteristica("Tria el jugador 2", 1, personatges.size()) - 1;
        }
        combat partida = new combat(personatges.get(idx1), personatges.get(idx2), scanner);
        partida.iniciarCombat();
    }

    private void mostrarPersonatgesPerSeleccio(ArrayList<personatge> personatges) {
        System.out.println(AZUL + "Personatges disponibles:" + RESET);
        for (int i = 0; i < personatges.size(); i++) {
            personatge p = personatges.get(i);
            System.out.println((i + 1) + ") " + p.getNom() + " (" + p.getRaca() + ")");
        }
    }

    // ─────────────────────────────────────────────
    // UTILITATS
    // ─────────────────────────────────────────────

    private boolean personatgesComplets(ArrayList<personatge> personatges) {
        return personatges.size() >= 2;
    }

    private int generarTorpesaAleatoria() {
        return (int) (Math.random() * 11);
    }

    private int[] generarStatsAleatoris() {
        int[] stats = new int[6];
        int puntsTotals = 60;
        int puntsMinims = 6 * 5;
        int puntsRestants = puntsTotals - puntsMinims;

        for (int i = 0; i < 6; i++) {
            stats[i] = 5;
        }

        for (int i = 0; i < 6; i++) {
            int maximAfegir = Math.min(15, puntsRestants);
            int puntsAfegits;
            if (puntsRestants == 0) {
                puntsAfegits = 0;
            } else {
                puntsAfegits = (int) (Math.random() * (maximAfegir + 1));
            }
            stats[i] += puntsAfegits;
            puntsRestants -= puntsAfegits;
        }

        int index = 0;
        while (puntsRestants > 0) {
            if (stats[index] < 20) {
                stats[index]++;
                puntsRestants--;
            }
            index = (index + 1) % 6;
        }
        return stats;
    }

    private ArrayList<arma> crearArmesBase() {
        ArrayList<arma> armes = new ArrayList<>();
        armes.add(new arma("Espasa curta", "Espasa", 15, false));
        armes.add(new arma("Destral", "Destral", 20, false));
        armes.add(new arma("Arc llarg", "Arc", 18, false));
        armes.add(new arma("Daga", "Daga", 10, false));
        armes.add(new arma("Bastó màgic", "Bastó", 25, true));
        return armes;
    }

    private void omplirInventari(personatge jugador) {
        System.out.println(AZUL + "Omplir inventari d'armes:" + RESET);
        System.out.println(CIAN + "Armes disponibles:" + RESET);
        for (int i = 0; i < armesBase.size(); i++) {
            System.out.println((i + 1) + ") " + armesBase.get(i));
        }
        int total = demanarCaracteristica("Quantes armes vols afegir", 0, 5);
        for (int i = 0; i < total; i++) {
            int index = demanarCaracteristica("Tria arma #" + (i + 1), 1, armesBase.size()) - 1;
            arma triada = armesBase.get(index);
            jugador.afegirArma(triada);
        }
        if (!jugador.getInventariArmes().isEmpty()) {
            System.out.println(AMARILLO + "Vols equipar una arma ara? (s/n)" + RESET);
            String resposta = scanner.nextLine().trim().toLowerCase();
            if (resposta.equals("s")) {
                equiparDesDeInventari(jugador);
            }
        }
    }

    private void omplirInventariAutomatic(personatge jugador) {
        int total = (int) (Math.random() * 3) + 1;
        for (int i = 0; i < total; i++) {
            int index = (int) (Math.random() * armesBase.size());
            jugador.afegirArma(armesBase.get(index));
        }
        for (int i = 0; i < jugador.getInventariArmes().size(); i++) {
            arma candidata = jugador.getInventariArmes().get(i);
            if (jugador.equiparArma(candidata)) {
                return;
            }
        }
    }

    private void equiparDesDeInventari(personatge jugador) {
        System.out.println(CIAN + "Armes a l'inventari:" + RESET);
        for (int i = 0; i < jugador.getInventariArmes().size(); i++) {
            System.out.println((i + 1) + ") " + jugador.getInventariArmes().get(i));
        }
        boolean equipada = false;
        while (!equipada) {
            int opcio = demanarCaracteristica("Tria una arma per equipar", 1, jugador.getInventariArmes().size());
            arma triada = jugador.getInventariArmes().get(opcio - 1);
            if (jugador.equiparArma(triada)) {
                System.out.println(VERDE + "Arma equipada: " + triada.getNom() + RESET);
                equipada = true;
            } else {
                System.out.println(ROJO + "No pots equipar aquesta arma amb la teva intel·ligència actual." + RESET);
            }
        }
    }
    private void entradaInvalida() {
        System.out.println(ROJO + "Valor invàlid, torna-ho a intentar." + RESET);
    }
}
