package lk.jiat.api;

import com.google.gson.JsonObject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/api/part-c")
public class PartCServlet extends HttpServlet {
    private int complaintCounter = 101;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String description = req.getParameter("description");
        String severity = req.getParameter("severity"); // LOW, MEDIUM, HIGH

        int id = complaintCounter++;
        List<String> logs = new ArrayList<>();

        logs.add("[System] New Complaint #" + id + " Submitted: " + description);
        logs.add("[Local Staff] Received Complaint #" + id);

        if ("LOW".equals(severity)) {
            logs.add("[Local Staff] ✅ Resolved Complaint #" + id);
        } else if ("MEDIUM".equals(severity)) {
            logs.add("[Local Staff] ⚠️ Escalating Complaint #" + id + " to Supervisor...");
            logs.add("[Supervisor] Received Complaint #" + id);
            logs.add("[Supervisor] ✅ Resolved Complaint #" + id);
        } else {
            logs.add("[Local Staff] ⚠️ Escalating Complaint #" + id + " to Supervisor...");
            logs.add("[Supervisor] 🚨 Escalating Complaint #" + id + " to City Manager...");
            logs.add("[City Manager] Received Critical Complaint #" + id);
            logs.add("[City Manager] ✅ Resolved Critical Complaint #" + id);
        }

        // JSON Response එක යැවීම
        JsonObject jsonResponse = new JsonObject();
        jsonResponse.addProperty("status", "success");

        // Logs ටික Gson Array එකකට දාලා යැවීම
        com.google.gson.JsonArray jsonLogs = new com.google.gson.JsonArray();
        for (String log : logs) {
            jsonLogs.add(log);
        }
        jsonResponse.add("logs", jsonLogs);

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8"); // මේක එකතු කරන්න
        resp.getWriter().write(jsonResponse.toString());
    }
}