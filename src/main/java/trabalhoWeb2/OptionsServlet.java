package trabalhoWeb2;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/methods")
public class OptionsServlet extends HttpServlet {
   
    private final String[] ALLOWED_METHODS = {"GET", "POST", "OPTIONS", "PUT", "DELETE"};

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        String methodsString = String.join(", ", ALLOWED_METHODS);
        
        req.setAttribute("methodsList", ALLOWED_METHODS);
        req.setAttribute("origemFluxo", "Requisição GET (Visualização no Navegador)");

        RequestDispatcher rd = req.getRequestDispatcher("/Methods/methods.jsp");
        rd.forward(req, resp);
    }

    @Override
    protected void doOptions(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       
        resp.setHeader("Allow", String.join(", ", ALLOWED_METHODS));
        resp.setStatus(HttpServletResponse.SC_OK);
    }
}