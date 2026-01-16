import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.Gson;

public class ConsultaAPI {

        public MonedaDTO buscarTasa(String monedaBase, String monedaDestino) {
            // URL de la API
            String direccion = "https://v6.exchangerate-api.com/v6/d05a5340da404923f2c14493/pair/" + monedaBase + "/" + monedaDestino;

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(direccion))
                    .build();

            try {
                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());

                // Gson convierte el JSON en Record
                return new Gson().fromJson(response.body(), MonedaDTO.class);
            } catch (Exception e) {
                throw new RuntimeException("No pude obtener la tasa de cambio.");
            }
        }
    }


