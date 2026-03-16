package com.sp.backend;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServlet;

public class Login extends HttpServlet  {
	@Override
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
	System.out.println("i am in service method......");
	}
}
