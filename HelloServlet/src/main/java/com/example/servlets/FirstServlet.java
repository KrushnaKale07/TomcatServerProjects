package com.example.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//URL Mapping or URL Pattern:  /welcome
//Annotation: @WebServlet

//@WebServlet("/welcome")
//@WebServlet( urlPatterns = {"/first123"})
//@WebServlet( urlPatterns = {"/first123","/welcome"})
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public FirstServlet() {
		System.out.println("Inside constructor of " + this.getClass().getSimpleName());
	}

	// ServletConfig config: jakarta.servlet
	public void init(ServletConfig config) throws ServletException {
		System.out.println("Inside init() method of " + this.getClass().getSimpleName());
	}

	// HttpServletRequest request: jakarta.servlet.http
	// HttpServletResponse response: jakarta.servlet.http
	// throws IOException: java.io
	// throws ServletException: jakarta.servlet
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("Inside service() method of " + this.getClass().getSimpleName());

		response.setContentType("text/html");
		try (PrintWriter out = response.getWriter()) {
			out.println("<HTML>");
			out.println("<HEAD>");
			out.println("<TITLE>First Servlet</TITLE>");
			out.println("</HEAD>");
			out.println("<BODY>");
			out.println("<H1>Hello from First Servlet:" + Thread.currentThread() + "</H1>");
			out.println("</BODY>");
			out.println("</HTML>");
		}
	}

	public void destroy() {
		System.out.println("Inside destroy() method of " + this.getClass().getSimpleName());
	}
}
