package util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileUtil {
    // readText(): lee ficheros de data/
    // writeText(): guarda en data/salida/
    // exists(): comprueba existencia.

    private static final String DATA_PATH = "data/";
    private static final String OUTPUT_PATH = "data/salida/";


public static boolean exists(String nombreArchivo){
    Path path = Path.of(DATA_PATH + nombreArchivo);
    return Files.exists(path);
}

public static String leerTexto(String nombreArchivo) throws IOException {
    Path path = Path.of(DATA_PATH + nombreArchivo);
    return Files.readString(path);
}

public static void escribirTexto(String nombreArchivo, String contenido)throws IOException {
    Path path = Path.of(OUTPUT_PATH + nombreArchivo);
    Files.writeString(path, contenido);
}


}
