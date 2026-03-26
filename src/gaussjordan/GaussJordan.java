package gaussjordan;

import util.MatrixLoader;

public class GaussJordan {

    private static final String PATH = "src/gaussjordan/data/";

    public static void main(String[] args) {
        System.out.println("--> Gauss-Jordanova metoda:");

        Matrix matrix = MatrixLoader.loadFromFile(PATH, args, "PraveJedno.txt", Matrix::loadFromFile);

        System.out.println("Matica po nacitani:");
        matrix.print();

        matrix.gaussJordan();

        System.out.println("Matica po uprave:");
        matrix.print();

        matrix.vyhodnotRiesenie();
    }
}
