package api;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * Clase ApiClient para realizar solicitudes HTTP a la API RESTful del backend. Proporciona métodos para enviar solicitudes POST con XML o JSON, y solicitudes GET, devolviendo el status y el body de la respuesta.
 */
public class ApiClient {

    // # Cliente HTTP con java.net.http.HttpClient:
    // # postXml(), postJson(), get(); devuelve status y body.

    private static final HttpClient CLIENT = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
    private static final String BASE_URL = "http://localhost:8080/api/v1";

    /**
     * Envía una solicitud POST con contenido XML a la ruta especificada.
     *
     * @param path el camino de la API al que se enviará la solicitud (ej. "/normativa/import")
     * @param xml  el contenido XML que se enviará en el cuerpo de la solicitud
     * @return la respuesta HTTP con el status y el body como String
     * @throws IOException          si ocurre un error de I/O durante la solicitud
     * @throws InterruptedException si la solicitud es interrumpida
     */
    public static HttpResponse<String> postXml(String path, String xml)
            throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .header("Content-Type", "application/xml")
                .POST(HttpRequest.BodyPublishers.ofString(xml))
                .build();

        return CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
    }

    /**
     * Envía una solicitud POST con contenido JSON a la ruta especificada.
     *
     * @param path el camino de la API al que se enviará la solicitud (ej. "/entregas/import")
     * @param json el contenido JSON que se enviará en el cuerpo de la solicitud
     * @return la respuesta HTTP con el status y el body como String
     * @throws IOException          si ocurre un error de I/O durante la solicitud
     * @throws InterruptedException si la solicitud es interrumpida
     */
    public static HttpResponse<String> postJson(String path, String json)
            throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        return CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
    }

    /**
     * Envía una solicitud GET a la ruta especificada.
     *
     * @param path el camino de la API al que se enviará la solicitud (ej. "/normativa")
     * @return la respuesta HTTP con el status y el body como String
     * @throws IOException          si ocurre un error de I/O durante la solicitud
     * @throws InterruptedException si la solicitud es interrumpida
     */
    public static HttpResponse<String> get(String path)
            throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .GET()
                .build();

        return CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
    }
}
