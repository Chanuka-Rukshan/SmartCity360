package lk.jiat.api;

import com.google.gson.JsonObject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.jiat.model.part_a.*;

import java.io.IOException;

@WebServlet("/api/part-a") // API Endpoint එක
public class PartAServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Frontend එකෙන් එවන JSON Data ටික කියවීම (Next.js එකෙන් එවන දේවල්)
        boolean useEncryption = Boolean.parseBoolean(req.getParameter("encryption"));
        boolean useAuthentication = Boolean.parseBoolean(req.getParameter("authentication"));
        boolean useCompression = Boolean.parseBoolean(req.getParameter("compression"));

        // 1. Basic Component එක
        DataStream stream = new EnergyMeterStream();

        // 2. Frontend එකේ Switches අනුව Decorate කිරීම
        if (useAuthentication) {
            stream = new AuthenticationDecorator(stream);
        }
        if (useEncryption) {
            stream = new EncryptionDecorator(stream);
        }
        if (useCompression) {
            stream = new CompressionDecorator(stream);
        }

        // 3. Data යැවීම සහ ප්‍රතිඵලය ගැනීම
        stream.writeData("Energy_Usage: 450kWh");
        String finalOutput = stream.readData();

        // 4. ප්‍රතිඵලය JSON විදිහට Frontend එකට යැවීම
        JsonObject jsonResponse = new JsonObject();
        jsonResponse.addProperty("status", "success");
        jsonResponse.addProperty("result", finalOutput);

        resp.setContentType("application/json");
        resp.getWriter().write(jsonResponse.toString());
    }
}