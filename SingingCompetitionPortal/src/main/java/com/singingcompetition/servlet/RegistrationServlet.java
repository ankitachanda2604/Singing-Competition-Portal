package com.singingcompetition.servlet;

import com.singingcompetition.model.Participant;
import com.singingcompetition.store.ParticipantStore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * RegistrationServlet
 * Phase 2 (CLO2) & Phase 3 (CLO3) Implementation.
 * 
 * Handles HTTP POST request sent from registration.html form.
 * Reads form parameters, executes server-side validation, creates Participant model,
 * saves to in-memory ParticipantStore, establishes user session via HttpSession,
 * and renders a dynamic HTML confirmation response.
 */
@WebServlet(name = "RegistrationServlet", urlPatterns = {"/register"})
public class RegistrationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Handles HTTP GET request.
     * Redirects users who directly navigate to /register back to the registration form.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("registration.html");
    }

    /**
     * Handles HTTP POST request for registration submission.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Set request character encoding and response content type
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // 1. Read form parameters using request.getParameter()
        String name = request.getParameter("name");
        String ageStr = request.getParameter("age");
        String gender = request.getParameter("gender");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String category = request.getParameter("category");
        String experience = request.getParameter("experience");
        String language = request.getParameter("language");
        String songType = request.getParameter("songType");

        // 2. Server-side validation
        StringBuilder errorMsg = new StringBuilder();

        if (name == null || name.trim().isEmpty()) {
            errorMsg.append("Full Name is required.<br>");
        }

        int age = 0;
        try {
            if (ageStr == null || ageStr.trim().isEmpty()) {
                errorMsg.append("Age is required.<br>");
            } else {
                age = Integer.parseInt(ageStr.trim());
                if (age < 5 || age > 100) {
                    errorMsg.append("Age must be between 5 and 100 years.<br>");
                }
            }
        } catch (NumberFormatException e) {
            errorMsg.append("Age must be a valid number.<br>");
        }

        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            errorMsg.append("A valid email address is required.<br>");
        }

        if (phone == null || !phone.replaceAll("[^0-9]", "").matches("\\d{10}")) {
            errorMsg.append("Phone number must contain exactly 10 digits.<br>");
        }

        if (category == null || category.trim().isEmpty() || category.equalsIgnoreCase("select")) {
            errorMsg.append("Please select a valid singing category.<br>");
        }

        // 3. Handle validation failure
        if (errorMsg.length() > 0) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'><title>Registration Error | Singing Competition</title>");
            out.println("<link rel='stylesheet' href='css/style.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println(getNavigationHtml("register"));
            out.println("<div class='container' style='max-width: 700px; margin: 40px auto; padding: 20px;'>");
            out.println("<div class='card error-card' style='border-top: 5px solid #dc2626; padding: 30px; text-align: center;'>");
            out.println("<div style='font-size: 50px; color: #dc2626;'>&#9888;</div>");
            out.println("<h2 style='color: #dc2626; margin-top: 10px;'>Registration could not be completed.</h2>");
            out.println("<p style='color: #4b5563; font-size: 16px; margin: 15px 0;'>Please check your information and try again:</p>");
            out.println("<div style='background: #fef2f2; border: 1px solid #fecaca; border-radius: 8px; padding: 15px; text-align: left; color: #991b1b;'>");
            out.println(errorMsg.toString());
            out.println("</div>");
            out.println("<div style='margin-top: 25px;'>");
            out.println("<a href='registration.html' class='btn btn-primary'>&larr; Return to Registration Form</a>");
            out.println("</div>");
            out.println("</div>");
            out.println("</div>");
            out.println(getFooterHtml());
            out.println("</body>");
            out.println("</html>");
            return;
        }

        // 4. Generate dynamic Registration ID (e.g. SC006)
        String registrationId = ParticipantStore.generateNextId();

        // 5. Create Participant Model and store in ArrayList
        Participant participant = new Participant(
            registrationId,
            name.trim(),
            age,
            (gender != null ? gender : "Unspecified"),
            email.trim(),
            phone.trim(),
            (address != null ? address.trim() : ""),
            category.trim(),
            (experience != null ? experience.trim() : "Beginner"),
            (language != null ? language.trim() : "Standard"),
            (songType != null ? songType.trim() : "General"),
            null
        );
        ParticipantStore.addParticipant(participant);

        // 6. Manage Session using HttpSession (Phase 3 Requirement)
        HttpSession session = request.getSession(true);
        session.setAttribute("registrationId", registrationId);
        session.setAttribute("participantName", participant.getName());
        session.setAttribute("participantCategory", participant.getCategory());
        session.setAttribute("participantEmail", participant.getEmail());

        // 7. Output Dynamic HTML Confirmation Response
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Registration Confirmed | Singing Competition</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println(getNavigationHtml("register"));

        out.println("<div class='container' style='max-width: 800px; margin: 40px auto; padding: 20px;'>");
        out.println("<div class='card confirmation-card' style='border-top: 5px solid #10b981; padding: 35px;'>");
        
        // Confirmation Banner
        out.println("<div style='text-align: center; margin-bottom: 25px;'>");
        out.println("<div style='width: 70px; height: 70px; background: #d1fae5; color: #059669; border-radius: 50%; display: flex; align-items: center; justify-content: center; font-size: 36px; margin: 0 auto 15px;'>&#10004;</div>");
        out.println("<h1 style='color: #065f46; font-size: 28px; margin-bottom: 8px;'>Registration Successful!</h1>");
        out.println("<p style='color: #4b5563; font-size: 16px;'>Thank you for registering for the National Singing Competition 2026.</p>");
        out.println("</div>");

        // Dynamic Badge Callout
        out.println("<div style='background: linear-gradient(135deg, #4f46e5 0%, #7c3aed 100%); color: white; border-radius: 12px; padding: 20px; text-align: center; margin-bottom: 30px; box-shadow: 0 4px 12px rgba(79, 70, 229, 0.25);'>");
        out.println("<div style='font-size: 14px; text-transform: uppercase; letter-spacing: 1.5px; opacity: 0.9;'>Your Official Registration ID</div>");
        out.println("<div style='font-size: 38px; font-weight: bold; letter-spacing: 2px; margin: 8px 0;'>" + registrationId + "</div>");
        out.println("<div style='font-size: 14px; opacity: 0.9;'>Please save this ID for audition day and stage verification</div>");
        out.println("</div>");

        // Submitted Details Summary Table
        out.println("<h3 style='color: #1f2937; margin-bottom: 15px; border-bottom: 2px solid #e5e7eb; padding-bottom: 8px;'>Submitted Registration Summary</h3>");
        out.println("<table class='data-table' style='width: 100%; margin-bottom: 25px;'>");
        out.println("<tr><th style='width: 35%;'>Participant Name</th><td><strong>" + escapeHtml(participant.getName()) + "</strong></td></tr>");
        out.println("<tr><th>Singing Category</th><td><span class='badge badge-category'>" + escapeHtml(participant.getCategory()) + "</span></td></tr>");
        out.println("<tr><th>Email Address</th><td>" + escapeHtml(participant.getEmail()) + "</td></tr>");
        out.println("<tr><th>Contact Phone</th><td>" + escapeHtml(participant.getPhone()) + "</td></tr>");
        out.println("<tr><th>Age & Gender</th><td>" + participant.getAge() + " yrs (" + escapeHtml(participant.getGender()) + ")</td></tr>");
        out.println("<tr><th>Experience Level</th><td>" + escapeHtml(participant.getExperience()) + "</td></tr>");
        out.println("<tr><th>Language & Song Type</th><td>" + escapeHtml(participant.getLanguage()) + " / " + escapeHtml(participant.getSongType()) + "</td></tr>");
        out.println("<tr><th>Residential Address</th><td>" + escapeHtml(participant.getAddress()) + "</td></tr>");
        out.println("<tr><th>Submission Timestamp</th><td>" + participant.getRegistrationTime() + "</td></tr>");
        out.println("</table>");

        // Action Buttons
        out.println("<div style='display: flex; gap: 12px; flex-wrap: wrap; justify-content: center; margin-top: 30px;'>");
        out.println("<a href='my-registration' class='btn btn-secondary'>View My Session Info</a>");
        out.println("<a href='participants' class='btn btn-primary'>View All Participants (GET)</a>");
        out.println("<a href='dashboard' class='btn btn-outline'>Organizer Dashboard</a>");
        out.println("<a href='registration.html' class='btn btn-outline'>Register Another</a>");
        out.println("</div>");

        out.println("</div>"); // card
        out.println("</div>"); // container
        out.println(getFooterHtml());
        out.println("</body>");
        out.println("</html>");
    }

    private static String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#39;");
    }

    public static String getNavigationHtml(String active) {
        return "<nav class='navbar'>" +
               "<div class='nav-container'>" +
               "<a href='index.html' class='nav-logo'>&#9835; Singing Competition Portal</a>" +
               "<ul class='nav-links'>" +
               "<li><a href='index.html' " + (active.equals("home") ? "class='active'" : "") + ">Home</a></li>" +
               "<li><a href='about.html' " + (active.equals("about") ? "class='active'" : "") + ">About</a></li>" +
               "<li><a href='categories.html' " + (active.equals("categories") ? "class='active'" : "") + ">Categories</a></li>" +
               "<li><a href='registration.html' " + (active.equals("register") ? "class='active'" : "") + ">Register</a></li>" +
               "<li><a href='login.html' " + (active.equals("login") ? "class='active'" : "") + ">Login</a></li>" +
               "<li><a href='contact.html' " + (active.equals("contact") ? "class='active'" : "") + ">Contact</a></li>" +
               (active.equals("dashboard") ? "<li><a href='dashboard' class='active'>Dashboard</a></li><li><a href='logout'>Logout</a></li>" : "") +
               "</ul>" +
               "</div>" +
               "</nav>";
    }

    public static String getFooterHtml() {
        return "<footer class='footer'>" +
               "<div class='footer-container'>" +
               "<div class='footer-section'>" +
               "<h4>Singing Competition Registration Portal</h4>" +
               "<p>An online web portal for participant registration, category management, audition passes, and organizer records.</p>" +
               "</div>" +
               "<div class='footer-section'>" +
               "<h4>Quick Links</h4>" +
               "<p><a href='index.html'>Home</a> &bull; <a href='about.html'>About</a> &bull; <a href='categories.html'>Categories</a> &bull; <a href='registration.html'>Register</a></p>" +
               "<p><a href='participants'>Participant Directory</a> &bull; <a href='dashboard'>Dashboard</a></p>" +
               "</div>" +
               "<div class='footer-section'>" +
               "<h4>Support</h4>" +
               "<p>For assistance, contact the organizing helpdesk via the contact page.</p>" +
               "</div>" +
               "</div>" +
               "<div class='footer-bottom'>" +
               "<p>&copy; 2026 Singing Competition Registration Portal &bull; All Rights Reserved</p>" +
               "</div>" +
               "</footer>";
    }
}
