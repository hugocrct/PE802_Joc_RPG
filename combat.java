package POO.Practiques.PE802_Joc_RPG;

import java.util.InputMismatchException;
import java.util.Scanner;

import static POO.Practiques.PE802_Joc_RPG.joc.*;

public class combat {
    private personatge jugador1;
    private personatge jugador2;
    private int torn;
    private Scanner scanner;

    public combat(personatge j1, personatge j2, Scanner sc) {
        this.jugador1 = j1;
        this.jugador2 = j2;
        this.torn = 1;
        this.scanner = sc;
    }

    // ─────────────────────────────────────────────
    // LÒGICA DE COMBAT
    // ─────────────────────────────────────────────

    public void iniciarCombat() {
        System.out.println(VERDE + "COMBAT INICIAT" + RESET);
        System.out.println(CIAN + jugador1.getNom() + " vs " + jugador2.getNom() + RESET);

        while (!hiHaGuanyador()) {
            personatge atacant;
            personatge defensor;

            if (torn % 2 != 0) {
                atacant = jugador1;
                defensor = jugador2;
            } else {
                atacant = jugador2;
                defensor = jugador1;
            }
            executarTorn(atacant, defensor);
            torn++;
        }

        System.out.println(VERDE + "Guanyador: " + getGuanyador().getNom() + RESET);
    }

    public void executarTorn(personatge atacant, personatge defensor) {
        System.out.println(AMARILLO + "Torn " + torn + " — " + atacant.getNom() + RESET);

        if (!atacant.getInventariArmes().isEmpty()) {
            System.out.println(AMARILLO + "Vols canviar d'arma? (s/n)" + RESET);
            String resposta = scanner.nextLine().trim().toLowerCase();
            if (resposta.equals("s")) {
                canviarArma(atacant);
            }
        }

        boolean ataca = triarAccio(atacant);

        if (ataca) {
            atacant.setDefensant(false);
            int dany = atacant.atacar();
            String racaDefensor = defensor.getRaca();

            if (defensor.esquivar()) {
                System.out.println(VERDE + defensor.getNom() + " ha esquivat l'atac!" + RESET);
            } else {
                if (defensor.isDefensant()) {
                    if (racaDefensor.equalsIgnoreCase("nans")) {
                        dany = dany / 3;
                    } else {
                        dany = dany / 2;
                    }
                    System.out.println(
                            AMARILLO + defensor.getNom() + " es defensa i redueix el dany!" + RESET);
                }
                defensor.setSalut(defensor.getSalut() - dany);
                System.out.println(ROJO + atacant.getNom() + " fa " + dany + " de dany a " + defensor.getNom() + RESET);
                System.out.println(CIAN + "HP de " + defensor.getNom() + ": " + defensor.getSalut() + "/"
                        + defensor.getSalutMax() + RESET);
            }
            defensor.setDefensant(false);
        } else {
            atacant.setDefensant(true);
            System.out.println(AZUL + atacant.getNom() + " es posa en postura defensiva." + RESET);
        }

        mostrarEstat();

        atacant.regenerarVida();
        atacant.regenerarMana();
        defensor.regenerarVida();
        defensor.regenerarMana();
    }

    private boolean triarAccio(personatge jugador) {
        System.out.println(AMARILLO + jugador.getNom() + ": 1) Atacar  2) Defensar-se" + RESET);
        boolean valid = false;
        boolean ataca = true;
        while (!valid) {
            try {
                int opcio = scanner.nextInt();
                scanner.nextLine();
                switch (opcio) {
                    case 1: {
                        ataca = true;
                        valid = true;
                        break;
                    }
                    case 2: {
                        ataca = false;
                        valid = true;
                        break;
                    }
                    default: {
                        System.out.println(ROJO + "Introdueix 1 o 2:" + RESET);
                        break;
                    }
                }
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println(ROJO + "Valor invàlid." + RESET);
            }
        }
        return ataca;
    }

    private void canviarArma(personatge jugador) {
        System.out.println(AZUL + "Armes disponibles:" + RESET);
        for (int i = 0; i < jugador.getInventariArmes().size(); i++) {
            System.out.println((i + 1) + ") " + jugador.getInventariArmes().get(i));
        }
        System.out.print(AMARILLO + "Tria una arma: " + RESET);
        boolean valid = false;
        while (!valid) {
            try {
                int opcio = scanner.nextInt();
                scanner.nextLine();
                if (opcio >= 1 && opcio <= jugador.getInventariArmes().size()) {
                    arma triada = jugador.getInventariArmes().get(opcio - 1);
                    boolean equipada = jugador.equiparArma(triada);
                    if (equipada) {
                        System.out.println(VERDE + "Arma equipada: " + triada.getNom() + RESET);
                    }
                    valid = true;
                } else {
                    System.out.println(ROJO + "Opció no vàlida." + RESET);
                }
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println(ROJO + "Valor invàlid." + RESET);
            }
        }
    }

    public void mostrarEstat() {
        System.out.println(CIAN + jugador1.resumCombat() + RESET);
        System.out.println(CIAN + jugador2.resumCombat() + RESET);
    }

    // ─────────────────────────────────────────────
    // ESTAT DEL COMBAT
    // ─────────────────────────────────────────────

    public boolean hiHaGuanyador() {
        return jugador1.getSalut() == 0 || jugador2.getSalut() == 0;
    }

    public boolean getHiHaGuanyador() {
        return hiHaGuanyador();
    }

    public personatge getGuanyador() {
        if (jugador1.getSalut() == 0)
            return jugador2;
        if (jugador2.getSalut() == 0)
            return jugador1;
        return null;
    }

    @Override
    public String toString() {
        return "Combat{Jugador 1='" + jugador1 + "', Jugador 2='" + jugador2 + "', Torn=" + torn + "}";
    }
}