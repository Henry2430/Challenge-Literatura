package app.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class GutendexApi {

    public static JsonObject buscarLibro(String titulo) {
        try {
            String query = URLEncoder.encode(titulo, StandardCharsets.UTF_8);
            URL url = new URL("https://gutendex.com/books/?search=" + query);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            InputStreamReader reader = new InputStreamReader(conn.getInputStream());
            JsonObject response = JsonParser.parseReader(reader).getAsJsonObject();

            JsonArray results = response.getAsJsonArray("results");
            if (results.size() > 0) {
                return results.get(0).getAsJsonObject(); // devuelve el primer resultado
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // si no encuentra nada
    }
}



