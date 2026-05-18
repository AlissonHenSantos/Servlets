package trabalhoWeb2;

import java.io.BufferedReader;
import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/request"})
public class RequestManipulationServlet extends HttpServlet {

	@Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
       
	
        String nome = req.getParameter("nome");
        String email = req.getParameter("email");
        String mensagem = req.getParameter("mensagem");

     
        req.setAttribute("nome", nome);
        req.setAttribute("email", email);
        req.setAttribute("mensagem", mensagem);

        StringBuilder stringBuilder = new StringBuilder();
        BufferedReader bufferedReader = req.getReader();
        String line;
        
        while ((line = bufferedReader.readLine()) != null) {
            stringBuilder.append(line).append(System.lineSeparator());
        }
        
        String rawBody = stringBuilder.toString().trim();
        req.setAttribute("rawBody", rawBody);

        RequestDispatcher rd = req.getRequestDispatcher("/Request/request.jsp");
        rd.forward(req, resp);
    }
}
