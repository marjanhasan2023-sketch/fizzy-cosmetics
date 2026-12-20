import com.google.gson.*;
import java.net.URI;
import java.net.http.*;
import java.util.*;

/**
 * Downloads the cosmetic manifest and cape PNGs from GitHub Pages.
 * Call loadCapes() on a background thread, never the render thread.
 * Change BASE to your own GitHub Pages URL (keep the trailing slash).
 */
public class CosmeticLoader {
    private static final String BASE =
        "https://YOUR-USERNAME.github.io/fizzy-cosmetics/";
    private static final HttpClient HTTP = HttpClient.newHttpClient();

    /** Returns cosmetic id -> raw PNG bytes. */
    public static Map<String, byte[]> loadCapes() throws Exception {
        HttpRequest req = HttpRequest.newBuilder(URI.create(BASE + "manifest.json")).build();
        String json = HTTP.send(req, HttpResponse.BodyHandlers.ofString()).body();

        JsonArray list = JsonParser.parseString(json)
            .getAsJsonObject().getAsJsonArray("cosmetics");

        Map<String, byte[]> capes = new HashMap<>();
        for (JsonElement e : list) {
            JsonObject c = e.getAsJsonObject();
            if (!c.get("type").getAsString().equals("cape")) continue;
            HttpRequest img = HttpRequest.newBuilder(
                URI.create(BASE + c.get("file").getAsString())).build();
            byte[] png = HTTP.send(img, HttpResponse.BodyHandlers.ofByteArray()).body();
            capes.put(c.get("id").getAsString(), png);
        }
        return capes;
    }
}
