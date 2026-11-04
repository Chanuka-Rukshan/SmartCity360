package lk.jiat.api;

import com.google.gson.JsonObject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/api/part-e")
public class PartEServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int noiseLevel = Integer.parseInt(req.getParameter("noise"));
        boolean isParkingTime = Boolean.parseBoolean(req.getParameter("parking"));

        // Interpreter Pattern Evaluation (Terminal Expressions & AndExpression)
        int noiseLimitRule = 50;
        boolean parkingRule = true;

        boolean expr1Pass = noiseLevel <= noiseLimitRule;
        boolean expr2Pass = isParkingTime == parkingRule;
        boolean finalPolicyPass = expr1Pass && expr2Pass;

        // JSON Response එක සකස් කිරීම
        JsonObject jsonResponse = new JsonObject();
        jsonResponse.addProperty("status", "success");
        jsonResponse.addProperty("expr1Pass", expr1Pass);
        jsonResponse.addProperty("expr2Pass", expr2Pass);
        jsonResponse.addProperty("finalPolicyPass", finalPolicyPass);

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().write(jsonResponse.toString());
    }
}