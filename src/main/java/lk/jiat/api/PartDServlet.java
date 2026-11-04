package lk.jiat.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

@WebServlet("/api/part-d")
public class PartDServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Flyweight Factory simulation (Using a Set to track unique shared configs)
        Set<String> flyweightFactory = new HashSet<>();
        JsonArray sampleLights = new JsonArray();

        int totalLights = 10000;

        for (int i = 1; i <= totalLights; i++) {
            String configKey = (i % 2 == 0) ? "Warm White_100W" : "Cool White_200W";
            flyweightFactory.add(configKey); // Duplicate configs are shared, not re-created

            // Take first 3 lights as samples for UI display
            if (i <= 3) {
                JsonObject light = new JsonObject();
                light.addProperty("id", "SL-" + i);
                light.addProperty("lat", String.format("%.4f", 6.9271 + (i * 0.0001)));
                light.addProperty("lon", String.format("%.4f", 79.8612 + (i * 0.0001)));
                light.addProperty("color", i % 2 == 0 ? "Warm White" : "Cool White");
                light.addProperty("wattage", i % 2 == 0 ? "100W" : "200W");
                light.addProperty("behavior", i % 2 == 0 ? "Dim at midnight" : "Always bright");
                sampleLights.add(light);
            }
        }

        // JSON Response එක සකස් කිරීම
        JsonObject jsonResponse = new JsonObject();
        jsonResponse.addProperty("status", "success");
        jsonResponse.addProperty("totalLights", totalLights);
        jsonResponse.addProperty("sharedConfigs", flyweightFactory.size()); // Should be 2
        jsonResponse.addProperty("memorySaved", 99.98);
        jsonResponse.add("sampleLights", sampleLights);

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().write(jsonResponse.toString());
    }
}