package controller;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import model.Portfolio;

public class PortfolioServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Portfolio portfolio = new Portfolio(
                "Saurabh Kumar",
                "B.Tech CSE Student | Java & Web Developer",
                "Java, JSP, Servlet, MySQL, HTML, CSS"
        );

        request.setAttribute("portfolioData", portfolio);
        RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
        rd.forward(request, response);
    }
}

