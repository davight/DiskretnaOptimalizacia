package util;

import java.util.Optional;

public class MatrixLoader {

    public static <T> T loadFromFile(String path, String[] args, String defaultName, Loader<T> supplier) {
        String fileName = args.length == 0 ? defaultName : args[0];
        System.out.println("Nacitavam maticu zo suboru: " + path + fileName);
        Optional<T> matrixOptional = supplier.load(path + fileName);
        if (matrixOptional.isEmpty()) {
            System.out.println("Nepodarilo sa nacitat maticu zo suboru: " + path + fileName);
            System.exit(1);
        }
        return matrixOptional.get();
    }

    @FunctionalInterface
    public interface Loader<T> {
        Optional<T> load(String fileName);
    }
}
