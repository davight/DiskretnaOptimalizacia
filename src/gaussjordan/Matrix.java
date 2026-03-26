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
                for (int j = 0; j < pocStl; j++) {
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
        this.pocStl = pocStl;
        pole = new double[pocRia][pocStl];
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
        throw new NotYetImplemented();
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
        throw new NotYetImplemented();
    }
}
