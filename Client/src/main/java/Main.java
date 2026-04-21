import api.ApiClient;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.ReporteMensualResponse;
import service.ReporteXmlExporter;
import util.FileUtil;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {

    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        menuPrincipal();
    }

    /**
     * Muestra el menú principal, pide la opción al usuario y ejecuta la acción correspondiente. Permanece en el menú hasta que el usuario elija salir (opción "0").
     */
    public static void menuPrincipal(){
        String opcion;

        do {
            mostrarOpciones();
            opcion = pedirOpcion();

            switch (opcion) {
                case "1":
                    importarNormativa();
                    break;

                case "2":
                    importarEntregas();
                    break;

                case "3":
                    consultarEntrega();
                    break;

                case "4":
                    generarReporte();
                    break;

                case "0":
                    System.out.println("Saliendo de EcoRecicla");
                    break;

                default:
                    System.out.println("Elija una opción correcta");
            }

        } while (!opcion.equals("0"));
    }

    /**
     * Muestra el menú de opciones al usuario.
     */
    public static void mostrarOpciones(){
        System.out.println("=======================================");
        System.out.println("        🌱 ECORECICLA LITE 🌱         ");
        System.out.println("=======================================");
        System.out.println("Seleccione una opción:");
        System.out.println();
        System.out.println(" 1️⃣  Importar normativa ");
        System.out.println(" 2️⃣  Importar entregas ");
        System.out.println(" 3️⃣  Consultar entrega por ID");
        System.out.println(" 4️⃣  Generar reporte + Exportar XML");
        System.out.println();
        System.out.println(" 0️⃣  Salir del sistema");
        System.out.println("=======================================");
        System.out.print("👉 Opción: ");
    }

    /**
     * Pide al usuario que introduzca una opción y devuelve la cadena introducida.
     * @return
     */
    public static String pedirOpcion(){
        return teclado.nextLine();
    }

    /**
     * Pide al usuario el nombre del archivo de normativa, lee su contenido, hace una petición POST a /normativa/import con el XML y muestra la respuesta.
     */
    public static void importarNormativa(){

        String nombreNormativa = pedirOpcion();

        try {
            if (!FileUtil.exists(nombreNormativa)) {
                System.out.println("No se encuentra el archivo data/normativa.xml");
                return;
            }

            String xml = FileUtil.leerTexto(nombreNormativa);

            HttpResponse<String> response = ApiClient.postXml("/normativa/import", xml);

            System.out.println("Código HTTP: " + response.statusCode());
            System.out.println("Respuesta: " + response.body());

        } catch (IOException e) {
            System.out.println("Tipo de error: " + e.getClass().getName());
            System.out.println("Error leyendo el archivo normativa.xml: " + e.getMessage());
            e.printStackTrace();
        } catch (InterruptedException e) {
            System.out.println("La petición fue interrumpida: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    /**
     * Pide al usuario el nombre del archivo de entregas, lee su contenido, hace una petición POST a /entregas/import con el JSON y muestra la respuesta.
     */
    public static void importarEntregas(){

        String nombreEntrega = pedirOpcion();

        try {

            if (!FileUtil.exists(nombreEntrega)) {
                System.out.println("No se encuentra el archivo de entregas");
                return;
            }

            String json = FileUtil.leerTexto(nombreEntrega);

            var response = ApiClient.postJson("/entregas/import", json);

            System.out.println("Código HTTP: " + response.statusCode());
            System.out.println("Respuesta: " + response.body());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Pide al usuario el ID de una entrega, hace una petición GET a /entregas/{id} y muestra la respuesta formateada.+
     */
    public static void consultarEntrega(){
        try {
            System.out.print("Introduce el id de la entrega: ");
            String id = pedirOpcion();   // reutilizamos tu método del menú

            var response = ApiClient.get("/entregas/" + id);

            System.out.println("Código HTTP: " + response.statusCode());
            ObjectMapper mapper = new ObjectMapper();
            Object json = mapper.readValue(response.body(), Object.class);

            String pretty = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(json);

            System.out.println("Respuesta:");
            System.out.println(pretty);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Pide al usuario el centro y el mes, hace una petición GET a /reportes/mensual, muestra la respuesta formateada y guarda el reporte en JSON y XML en data/salida.
     */
    public static void generarReporte() {
        try {
            System.out.print("Introduce el centro: ");
            String centro = pedirOpcion();

            System.out.print("Introduce el mes (YYYY-MM): ");
            String mes = pedirOpcion();

            var response = ApiClient.get("/reportes/mensual?centro=" + centro + "&mes=" + mes);

            System.out.println("Código HTTP: " + response.statusCode());

            if (response.statusCode() != 200) {
                System.out.println("Respuesta: " + response.body());
                return;
            }

            String json = response.body();

            String nombreJson = "reporte_" + centro + "_" + mes + ".json";
            String nombreXml = "reporte_" + centro + "_" + mes + ".xml";

            ObjectMapper mapper = new ObjectMapper();
            ReporteMensualResponse objetoJson = mapper.readValue(json, ReporteMensualResponse.class);
            String prettyJson = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(objetoJson);

            FileUtil.escribirTexto(nombreJson, prettyJson);

            ReporteMensualResponse reporte = mapper.readValue(json, ReporteMensualResponse.class);

            ReporteXmlExporter.writeXml(reporte, nombreXml);

            System.out.println("Reporte JSON guardado en: data/salida/" + nombreJson);
            System.out.println("Reporte XML guardado en: data/salida/" + nombreXml);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}