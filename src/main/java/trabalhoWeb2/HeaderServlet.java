package trabalhoWeb2;

import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet(urlPatterns = {"/headers"})
public class HeaderServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		Map<String, String> headerMap = new HashMap<>();
		
		
        Enumeration<String> headerNames = req.getHeaderNames();
       
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            String headerValue = req.getHeader(headerName);
            headerMap.put(headerName, headerValue);
        }
        
        req.setAttribute("headersMap", headerMap);
        req.setAttribute("ipUsuario", req.getRemoteAddr());
        req.setAttribute("protocolo", req.getProtocol());
       
        
		RequestDispatcher rd = req.getRequestDispatcher("/Header/header.jsp");
		rd.forward(req, resp);
		
	}

}
