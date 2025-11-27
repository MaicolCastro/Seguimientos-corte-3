package util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    public static <T> void guardar(String ruta, List<T> lista) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ruta))) {
            oos.writeObject(lista);
        } catch (Exception e) {
            System.out.println("Error al guardar archivo: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> List<T> cargar(String ruta) {
        File file = new File(ruta);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))) {
            return (List<T>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Error al cargar archivo: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
