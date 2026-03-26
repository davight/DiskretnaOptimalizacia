package simplex;

import util.NotYetImplemented;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Optional;
import java.util.Scanner;

public class Matrix {

    private final int m;        // aktualny pocet podmienok v modeli (bez pomocneho riadku)
    private final int n;        // aktualny pocet stlpcov matice - pocet premennych (bez stlpca pravych stran a stlpca x0)

    private double[][] a;       // simplexova tabulka - hodnoty  (m+1 riadkov, n+2 stlpcov)
    private double[] x;         // vysledok - krajny bod
    private int[] B;            // baza - su tu ulozene indexy stlpcov, kde sa nachadza pivotovy prvok pre prislusny riadok
    private int r;              // pivotovy riadok
    private int s;              // pivotovy stlpec
    private boolean nemaOpt;    //false = nasli sme optimalne riesenie, true = este sme optimum nenasli
    private boolean nemaRies;   //false = nasli sme pivota, true = nenasli sme pivota = koncime

    public static Optional<Matrix> loadFromFile(String fileName) {
        try (Scanner citac = new Scanner(new File(fileName))) {
            int m = citac.nextInt();
            int n = citac.nextInt();
            Matrix mat = new Matrix(m, n);

            for (int i = 0; i < m + 1; i++) { // pre vsetky riadky
                mat.a[i][0] = 0;
                for (int j = 1; j < n + 2; j++) { // pre vsetky stlpce
                    mat.a[i][j] = citac.nextDouble();  // nacitanie hodnoty prvku zo suboru
                }
            }
            mat.a[0][0] = 1;    //nastavenie hodnoty v pomocnom riadku v stlpci x0
            mat.B[0] = 0;       //nastavenie bazy v pomocnom riadku

            for (int i = 1; i < m + 1; i++) { // pre vsetky riadky nacita bazu
                mat.B[i] = citac.nextInt();
            }
            return Optional.of(mat);
        } catch (FileNotFoundException ignored) {
            System.out.println("AAAAAAAAAA");
        }
        return Optional.empty();
    }

    private Matrix(int pocRiadkov, int pocStlpcov) {
        m = pocRiadkov;                 // inicializuje pocet riadkov modelu (strukt.podmienky)
        n = pocStlpcov;                 // inicializuje pocet stlpcov (premennych - bez stlpca x0 a pravej strany)
        a = new double [m+1][n+2];      // vytvori maticu a
        x = new double [m+1];           // vytvori pole pre riesenie
        B = new int [m+1];              // vytvori bazu - indexy bazicnych premennych
    }

    /**
     * Prints to the console
     */
    public void print() {
        print(System.out);
    }

    /**
     * Prints to the stream
     */
    public void print(PrintStream out) {
        out.println("Simplexova tabulka: ");
        for (int i = 0; i < m + 1; i++) {
            for (int j = 0; j < n + 1; j++) {  //pre vsetky stlpce
                out.printf("%8.2f", a[i][j]);
            }
            out.print(" | ");
            out.printf("%8.2f", a[i][n+1]);
            out.println();
        }

        out.println("Hodnota UF: " + a[0][n+1]);
        out.print(" | ");
        for (int i = 1; i < m+1; i++) {
            out.print("x[" + B[i] + "] = ");
            out.printf("%8.2f", a[i][n+1]);
            out.print(" | ");
        }
        out.println("\n");
    }

    public void simplexovaMetoda() {
        while (true) {
            if (stlpcovePravidlo()) {
                nemaOpt = true;
                break; // optimum
            }
            if (riadkovePravidlo()) {
                nemaRies = true;
                break; // neohranicene
            }
            pivotovaTransformacia();
            print();
        }
        if (nemaRies) {
            System.out.println("Uloha nema riesenie z dovodu neohranicenosti!");
        }
    }

    /**
     * @return {@code True} ak sa nenasiel pivotovy stlpec
     */
    public boolean stlpcovePravidlo() {
        s = -1;
        double max = 0;

        for (int j = 1; j <= n; j++) {
            if (a[0][j] > max) {
                max = a[0][j];
                s = j;
            }
        }

        // nenasiel sa kladny koeficient
        return s == -1;
    }

    /**
     * @return {@code True} ak sa nenasiel pivotovy riadok
     */
    public boolean riadkovePravidlo() {
        r = -1;
        double min = Double.POSITIVE_INFINITY;

        for (int i = 1; i <= m; i++) {
            if (a[i][s] > 0) {
                double ratio = a[i][n + 1] / a[i][s];

                if (ratio < min) {
                    min = ratio;
                    r = i;
                }
            }
        }

        // nenasiel sa vhodny riadok
        return r == -1;
    }

    public void pivotovaTransformacia() {
        double pivot = a[r][s];

        for (int j = 0; j <= n + 1; j++) {
            a[r][j] /= pivot;
        }

        for (int i = 0; i <= m; i++) {
            if (i != r) {
                double factor = a[i][s];

                for (int j = 0; j <= n + 1; j++) {
                    a[i][j] -= factor * a[r][j];
                }
            }
        }

        B[r] = s;
    }
}
