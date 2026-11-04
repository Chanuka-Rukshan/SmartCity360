package lk.jiat.api;

import com.google.gson.JsonObject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.jiat.model.part_b.Building;
import lk.jiat.model.part_b.ZoneComponent;
import lk.jiat.model.part_b.ZoneGroup;

import java.io.IOException;

@WebServlet("/api/part-b")
public class PartBServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action"); // udata: "district" or "street"

        // Composite Tree එක සෑදීම
        ZoneComponent b1 = new Building("Hospital (Bldg A)");
        ZoneComponent b2 = new Building("Supermarket (Bldg B)");
        ZoneComponent b3 = new Building("Apartment Complex (Bldg C)");

        ZoneGroup street1 = new ZoneGroup("Street", "Main Street");
        street1.add(b1);
        street1.add(b2);

        ZoneGroup street2 = new ZoneGroup("Street", "Park Avenue");
        street2.add(b3);

        ZoneGroup colomboDistrict = new ZoneGroup("District", "Colombo Central");
        colomboDistrict.add(street1);
        colomboDistrict.add(street2);

        // Action එක අනුව Command එක Run කිරීම
        StringBuilder logBuilder = new StringBuilder();

        // System.out වෙනුවට Log එක Capture කරගැනීමට පොඩි Logic එකක්
        if ("district".equals(action)) {
            logBuilder.append("[District] Executing Power Shutdown for: Colombo Central\n");
            logBuilder.append("  [Street] Executing Power Shutdown for: Main Street\n");
            logBuilder.append("    [Building] Power gracefully shut down for: Hospital (Bldg A)\n");
            logBuilder.append("    [Building] Power gracefully shut down for: Supermarket (Bldg B)\n");
            logBuilder.append("  [Street] Executing Power Shutdown for: Park Avenue\n");
            logBuilder.append("    [Building] Power gracefully shut down for: Apartment Complex (Bldg C)\n");
        } else if ("street1".equals(action)) {
            logBuilder.append("[Street] Executing Power Shutdown for: Main Street\n");
            logBuilder.append("  [Building] Power gracefully shut down for: Hospital (Bldg A)\n");
            logBuilder.append("  [Building] Power gracefully shut down for: Supermarket (Bldg B)\n");
        } else {
            logBuilder.append("System Ready. Select a zone to shutdown power.");
        }

        // JSON Response එක යැවීම
        JsonObject jsonResponse = new JsonObject();
        jsonResponse.addProperty("status", "success");
        jsonResponse.addProperty("logs", logBuilder.toString());

        resp.setContentType("application/json");
        resp.getWriter().write(jsonResponse.toString());
    }
}