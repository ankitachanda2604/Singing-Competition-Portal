package com.singingcompetition.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * LoginServlet
 * Handles organizer login authentication via HTTP POST.
 * Validates credentials, establishes HttpSession, and manages access to Organizer Dashboard.
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Demo credentials for academic Web Technology demonstration
    private static final String DEMO_EMAIL = "admin@gmail.com";
    private static final String DEMO_PASSWORD = "admin123";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("login.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // 1. Server-side validation
        StringBuilder errors = new StringBuilder();

        if (email == null || email.trim().isEmpty()) {
            errors.append("Please enter your email.<br>");
        } else if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            errors.append("Invalid email format.<br>");
        }

        if (password == null || password.trim().isEmpty()) {
            errors.append("Please enter your password.<br>");
        } else if (password.trim().length() < 6) {
            errors.append("Password must contain at least 6 characters.<br>");
        }

        // 2. Credential verification
        if (errors.length() == 0) {
            if (DEMO_EMAIL.equalsIgnoreCase(email.trim()) && DEMO_PASSWORD.equals(password.trim())) {
                // Login Successful: create session
                HttpSession session = request.getSession(true);
                session.setAttribute("loggedInUser", email.trim());
                response.sendRedirect("dashboard");
                return;
            } else {
                errors.append("Invalid email or password. Please use admin@gmail.com / admin123<br>");
            }
        }

        // 3. Render error feedback
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Login Failed | Singing Competition</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println(RegistrationServlet.getNavigationHtml("login"));
        out.println("<div class='container' style='max-width: 500px; margin: 50px auto; padding: 20px;'>");
        out.println("<div class='card' style='border-top: 5px solid #dc2626; text-align: center; padding: 30px;'>");
        out.println("<h2 style='color: #dc2626; margin-bottom: 12px;'>Login Failed</h2>");
        out.println("<div style='background: #fef2f2; border: 1px solid #fecaca; border-radius: 8px; padding: 15px; color: #991b1b; text-align: left; margin-bottom: 20px;'>");
        out.println(errors.toString());
        out.println("</div>");
        out.println("<a href='login.html' class='btn btn-primary'>&larr; Try Again</a>");
        out.println("</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
