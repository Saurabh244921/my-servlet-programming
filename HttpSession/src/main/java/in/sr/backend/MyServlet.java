package in.sr.backend;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/login")
public class MyServlet extends HttpServlet {
@Override
protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	String myemail=req.getParameter("email1");
	String mypass= req.getParameter("pass1");
	
	PrintWriter out = res.getWriter();
	
	if(myemail.equals("saurabhkumar244921@gmail.com") && mypass.equals("Admin123")) {
//		req.setAttribute("name key", "Saurabh Kumar");
		HttpSession session = req.getSession();
		session.setAttribute("name key" , "Saurabh Kumar");
		RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp");
		rd.forward(req, res);
	}
	if(myemail.equals("prashantgangwar365@gmail.com") && mypass.equals("Admin1234")) {
//		req.setAttribute("name key", "prateek gangwar");
		HttpSession session = req.getSession();
		session.setAttribute("name key" , "prateek gangwar");
		RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp");
		rd.forward(req, res);
	}
	else {
		res.setContentType("text/html");
		out.print("<h3 style='color:red'>Entered Email & Password is Wrong</h3>");
		RequestDispatcher rd = req.getRequestDispatcher("/index.html");
		rd.include(req, res);
	}
}
}
