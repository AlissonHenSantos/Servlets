package trabalhoWeb2;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet(urlPatterns = { "/session" })
public class CoockieServlet extends HttpServlet{
	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Cookie[] cookies = req.getCookies();
        String usuario = null;

        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("X".equals(c.getName())) {
                    usuario = c.getValue();
                    break;
                }
            }
        }

        if (usuario == null) {
            Cookie userCookie = new Cookie("X", "Xesquedelecode1563");
            userCookie.setMaxAge(60 * 60);
            resp.addCookie(userCookie);
            req.setAttribute("isFirstVisit", true);
        } else {
            req.setAttribute("isFirstVisit", false);
            req.setAttribute("nomeUsuario", usuario);
        }

        RequestDispatcher rd = req.getRequestDispatcher("/Session/session.jsp");
        rd.forward(req, resp);
    }
}