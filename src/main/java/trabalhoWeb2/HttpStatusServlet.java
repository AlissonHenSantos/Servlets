package trabalhoWeb2;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = "/status")
public class HttpStatusServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String codeParam = req.getParameter("code");

        if (codeParam == null || codeParam.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            req.setAttribute("statusCode", 400);
            req.setAttribute("message", "Parâmetro 'code' ausente na URL.");
        } else {
            try {
                int statusCode = Integer.parseInt(codeParam);
                resp.setStatus(statusCode);
                req.setAttribute("statusCode", statusCode);

                switch (statusCode) {
                    case 200:
                        req.setAttribute("message", "200 OK: Resposta normal.");
                        break;
                    case 404:
                        req.setAttribute("message", "404 Not Found: Página não encontrada.");
                        break;
                    case 500:
                        req.setAttribute("message", "500 Internal Server Error: Erro interno detectado.");
                        break;
                    default:
                        req.setAttribute("message", "Status customizado recebido.");
                        break;
                }
            } catch (NumberFormatException e) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                req.setAttribute("statusCode", 400);
                req.setAttribute("message", "Código de status fornecido é inválido.");
            }
        }

        RequestDispatcher rd = req.getRequestDispatcher("/Status/status.jsp");
        rd.forward(req, resp);
    }
}