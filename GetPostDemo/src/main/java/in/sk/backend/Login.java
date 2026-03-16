package in.sk.backend;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/mylogin")
public class Login extends HttpServlet{
@Override
protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String myemail = (String) request.getParameter("name1");
	String mypass = (String) request.getParameter("pass1");
	
	if(myemail.equals("saurabhkumar244921@gmail.com")&& mypass.equals("Admin@123")) {
		System.out.println("success");
	}
	else {
		System.out.println("failed");
	}
}
}
