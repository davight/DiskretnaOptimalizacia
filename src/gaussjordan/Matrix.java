package gaussjordan;

import util.NotYetImplemented;

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Optional;
import java.util.Scanner;

public class Matrix {

    private final int pocRia;        // aktualny pocet riadkov matice
    private final int pocStl;        // aktualny pocet stlpcov matice (bez stlpca pravych stran)

    private double[][] pole;   // dvojrozmerne pole prvkov matice
    private int[] baza;        // baza - su tu ulozene indexy stlpcov, kde sa nachadza pivotovy prvok pre prislusny riadok

    public static Optional<Matrix> loadFromFile(String fileName) {
        try (Scanner citac = new Scanner(new java.io.File(fileName))) {
            int pocRia = citac.nextInt();
            int pocStl = citac.nextInt();
            Matrix mat = new Matrix(pocRia, pocStl);
            for (int i = 0; i < pocRia; i++) {
                for (int j = 0; j < pocStl + 1; j++) {
                    mat.pole[i][j] = citac.nextDouble();
                }
            }
            return Optional.of(mat);
        } catch (FileNotFoundException ignored) {
        }
        return Optional.empty();
    }

    private Matrix(int pocRia, int pocStl) {
        this.pocRia = pocRia;
        this.pocStl = pocStl + 1;
        pole = new double[pocRia][pocStl + 1];
        baza = new int[pocRia];
    }

    @Override
    public String toString() {
        StringBuilder vysledok = new StringBuilder();
        for (int i = 0; i < pocRia; i++) {
            for (int j = 0; j < pocStl; j++) {
                vysledok.append(String.format("%7.2f", pole[i][j]));
            }
            vysledok.append('\015').append('\012');
        }
        return vysledok.toString();
    }

    public void print() {
        print(System.out);
    }

    public void print(PrintStream out) {
        out.println(this);
    }

    public void gaussJordan() {
        for (int rIndex = 0; rIndex < pocRia; rIndex++) {
            double[] riadok =  pole[rIndex];
            int pivotIndex = najdiPivot(riadok, pocStl - 1);

            if (pivotIndex == -1) { // Tento riadok nema pivot, teda davame baza[i] = -1
                baza[rIndex] = -1;
                if (!jeNula(riadok[pocStl - 1])) {
                    System.out.println("Tato matica nema riesenie");
                    return;
                }
                continue;
            }

            baza[rIndex] = pivotIndex;
            double pivot = riadok[pivotIndex];
            vydel(riadok, pivot, pocStl);

            for (int rIndex2 = 0; rIndex2 < pocRia; rIndex2++) {
                if (rIndex2 == rIndex) {
                    continue;
                }

                double[] upravujuciRiadok = pole[rIndex2];
                double p = upravujuciRiadok[pivotIndex];

                if (jeNula(p)) { // uz je 0
                    continue;
                }

                double[] copy = riadok.clone();
                vynasob(copy, -p, pocStl);
                pripocitaj(upravujuciRiadok, copy, pocStl);
                pole[rIndex2] = upravujuciRiadok;
            }
        }
    }

    private boolean jeNula(double val) {
        return Math.abs(val) < 0.001;
    }

    private int najdiPivot(double[] vec, int velkost) {
        for (int i = 0; i < velkost; i++) {
            if (vec[i] != 0) {
                return i;
            }
        }
        return -1;
    }

    private double[] vydel(double[] vec, double delitel, int velkost) {
        for (int i = 0; i < velkost; i++) {
            vec[i] /= delitel;
        }
        return vec;
    }

    private double[] vynasob(double[] vec, double nasobok, int velkost) {
        for (int i = 0; i < velkost; i++) {
            vec[i] *= nasobok;
        }
        return vec;
    }

    private double[] pripocitaj(double[] vec, double[] plus, int velkost) {
        for (int i = 0; i < velkost; i++) {
            vec[i] += plus[i];
        }
        return vec;
    }

    public int pocetNenulovych(int indexRiadku) {
        int pocet = 0;
        for (int j = 0; j < pocStl + 1; j++)
        {
            if (pole[indexRiadku][j] != 0) {
                pocet++;
            }
        }
        return pocet;
    }

    public void vyhodnotRiesenie() {
        int hodnost = 0;
        for (int i = 0; i < pocRia; i++) {
            if (baza[i] != -1) {
                hodnost++;
            }
        }
        int hodnostRozsirenej = hodnost;
        for (int i = 0; i < pocRia; i++) {
            if (baza[i] == -1 && !jeNula(pole[i][pocStl - 1])) {
                hodnostRozsirenej++;
                break;
            }
        }
        int premenne = pocStl - 1;
        System.out.println("h(A): " + hodnost);
        System.out.println("h(A|b): " +  hodnostRozsirenej);
        System.out.println("n: " + premenne);
        if (hodnost < hodnostRozsirenej) {
            System.out.println("Sustava nema riesenie");
        } else if (hodnost == premenne) {
            System.out.println("Sustava ma prave jedno riesenie");
        } else {
            System.out.println("Sustava ma nekonecno rieseni");
        }
    }
}
