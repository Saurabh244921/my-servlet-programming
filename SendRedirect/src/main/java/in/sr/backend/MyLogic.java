package in.sr.backend;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/submitForm1")
public class MyLogic extends HttpServlet {
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String mysearch =(String) req.getParameter("search1");
//		res.sendRedirect("https://www.google.com/search?q="+mysearch);
		res.sendRedirect("https://www.google.com/search?q=google+translate+english+to+hindi&rlz=1C1ONGR_enIN1083IN1083&oq=google+translate+english+to+hindi&gs_lcrp=EgZjaHJvbWUyBggAEEUYOTIGCAEQRRhA0gEKMjc1ODhqMWoxNagCALACAA&sourceid=chrome&ie=UTF-8"+mysearch);
	}

}
