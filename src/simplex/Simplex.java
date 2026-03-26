package simplex;

import util.MatrixLoader;

public class Simplex {

    private static final String PATH = "src/simplex/data/";

    public static void main(String[] args) {
        System.out.println("--> Simplexova metoda:");

        Matrix matrix = MatrixLoader.loadFromFile(PATH, args, "first.txt", Matrix::loadFromFile);

        System.out.println("Matica po nacitani:");
        matrix.print();

        matrix.simplexovaMetoda();
    }
}
