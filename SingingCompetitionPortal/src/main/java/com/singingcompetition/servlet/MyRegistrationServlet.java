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
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * MyRegistrationServlet
 * Phase 3 (CLO3) Implementation: State Management & Java HttpSession.
 * 
 * Handles HTTP GET requests to "/my-registration".
 * Retrieves the currently active user session via request.getSession(false)
 * and reads stored session attributes ("registrationId", "participantName", "participantCategory").
 * Displays personalized participant badge, audition pass, and explains session lifecycle for college viva.
 */
@WebServlet(name = "MyRegistrationServlet", urlPatterns = {"/my-registration"})
public class MyRegistrationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // 1. Retrieve current session without creating a new one if absent
        HttpSession session = request.getSession(false);
        String regId = null;
        String sessionName = null;

        if (session != null) {
            regId = (String) session.getAttribute("registrationId");
            sessionName = (String) session.getAttribute("participantName");
        }

        Participant participant = null;
        if (regId != null) {
            participant = ParticipantStore.findById(regId);
        }

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>My Registration | Session Tracking</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println(RegistrationServlet.getNavigationHtml("session"));

        out.println("<div class='container' style='max-width: 900px; margin: 40px auto; padding: 20px;'>");

        if (participant != null) {
            // Case 1: Active Session Found with Participant Data
            out.println("<div class='card' style='border-top: 5px solid #4f46e5; padding: 35px;'>");
            out.println("<div style='display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; border-bottom: 2px solid #f3f4f6; padding-bottom: 20px; margin-bottom: 25px;'>");
            out.println("<div>");
            out.println("<span style='font-size: 13px; font-weight: bold; text-transform: uppercase; color: #4f46e5; letter-spacing: 1px;'>Official Audition Pass &bull; Session Active</span>");
            out.println("<h1 style='color: #111827; font-size: 26px; margin-top: 4px;'>Welcome, " + escapeHtml(participant.getName()) + "!</h1>");
            out.println("</div>");
            out.println("<div style='text-align: right;'>");
            out.println("<div class='badge badge-id' style='font-size: 18px; padding: 6px 16px;'>" + escapeHtml(participant.getRegistrationId()) + "</div>");
            out.println("<div style='font-size: 12px; color: #6b7280; margin-top: 4px;'>Registered ID</div>");
            out.println("</div>");
            out.println("</div>");

            out.println("<div style='display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 20px; margin-bottom: 25px;'>");
            out.println("<div style='background: #f9fafb; padding: 15px; border-radius: 8px;'>");
            out.println("<div style='font-size: 12px; color: #6b7280;'>Assigned Category</div>");
            out.println("<div style='font-size: 18px; font-weight: bold; color: #1e1b4b;'>" + escapeHtml(participant.getCategory()) + "</div>");
            out.println("</div>");

            out.println("<div style='background: #f9fafb; padding: 15px; border-radius: 8px;'>");
            out.println("<div style='font-size: 12px; color: #6b7280;'>Vocal Genre / Song Style</div>");
            out.println("<div style='font-size: 18px; font-weight: bold; color: #1e1b4b;'>" + escapeHtml(participant.getSongType()) + "</div>");
            out.println("</div>");

            out.println("<div style='background: #f9fafb; padding: 15px; border-radius: 8px;'>");
            out.println("<div style='font-size: 12px; color: #6b7280;'>Language</div>");
            out.println("<div style='font-size: 18px; font-weight: bold; color: #1e1b4b;'>" + escapeHtml(participant.getLanguage()) + "</div>");
            out.println("</div>");

            out.println("<div style='background: #f9fafb; padding: 15px; border-radius: 8px;'>");
            out.println("<div style='font-size: 12px; color: #6b7280;'>Skill Level</div>");
            out.println("<div style='font-size: 18px; font-weight: bold; color: #1e1b4b;'>" + escapeHtml(participant.getExperience()) + "</div>");
            out.println("</div>");
            out.println("</div>");

            out.println("<table class='data-table' style='width: 100%; margin-bottom: 25px;'>");
            out.println("<tr><th style='width: 30%;'>Participant Email</th><td>" + escapeHtml(participant.getEmail()) + "</td></tr>");
            out.println("<tr><th>Phone Number</th><td>" + escapeHtml(participant.getPhone()) + "</td></tr>");
            out.println("<tr><th>Age & Gender</th><td>" + participant.getAge() + " years old &bull; " + escapeHtml(participant.getGender()) + "</td></tr>");
            out.println("<tr><th>Audition Venue</th><td>Grand Auditorium, Main Campus, City Center</td></tr>");
            out.println("<tr><th>Registration Time</th><td>" + participant.getRegistrationTime() + "</td></tr>");
            out.println("</table>");

            // Academic Viva Box Explaining HttpSession
            SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss a");
            out.println("<div style='background: #eef2ff; border: 1px solid #c7d2fe; border-radius: 8px; padding: 18px; margin-top: 25px;'>");
            out.println("<h4 style='color: #3730a3; margin: 0 0 8px 0;'>&#128081; Academic Viva Concept: Java HttpSession Inspection</h4>");
            out.println("<p style='font-size: 13px; color: #4338ca; margin: 0 0 10px 0;'>This page retrieves state without querying any database using the server-side <code>HttpSession</code> object established during HTTP POST registration.</p>");
            out.println("<ul style='font-size: 12px; color: #3730a3; margin: 0; padding-left: 20px; line-height: 1.6;'>");
            out.println("<li><strong>Session ID:</strong> <code>" + session.getId() + "</code></li>");
            out.println("<li><strong>Creation Time:</strong> " + sdf.format(new Date(session.getCreationTime())) + "</li>");
            out.println("<li><strong>Stored Attributes:</strong> <code>registrationId=\"" + regId + "\", participantName=\"" + sessionName + "\"</code></li>");
            out.println("</ul>");
            out.println("</div>");

            out.println("<div style='margin-top: 25px; display: flex; gap: 10px; justify-content: flex-end;'>");
            out.println("<button onclick='window.print()' class='btn btn-outline'>Print Audition Slip</button>");
            out.println("<a href='participants' class='btn btn-primary'>View All Participants</a>");
            out.println("</div>");

            out.println("</div>"); // card

        } else {
            // Case 2: No active session
            out.println("<div class='card' style='text-align: center; padding: 50px;'>");
            out.println("<div style='font-size: 50px; color: #9ca3af; margin-bottom: 15px;'>&#127897;</div>");
            out.println("<h2 style='color: #374151; margin-bottom: 10px;'>No Active Registration Session</h2>");
            out.println("<p style='color: #6b7280; max-width: 550px; margin: 0 auto 20px; line-height: 1.6;'>");
            out.println("You have not submitted a registration form in this browser session yet, or your previous session has expired. ");
            out.println("Once you register, the servlet saves your Registration ID inside <code>HttpSession</code> to personalize this view.");
            out.println("</p>");

            out.println("<div style='display: flex; gap: 12px; justify-content: center; margin-top: 20px; flex-wrap: wrap;'>");
            out.println("<a href='registration.html' class='btn btn-primary'>Register Now (POST)</a>");
            out.println("<a href='participants' class='btn btn-secondary'>View Participant Directory</a>");
            out.println("</div>");

            // Quick lookup form
            out.println("<div style='max-width: 450px; margin: 35px auto 0; padding: 20px; background: #f9fafb; border-radius: 8px;'>");
            out.println("<h4 style='color: #1f2937; margin-bottom: 8px;'>Already Registered? Search by ID</h4>");
            out.println("<form action='search' method='get' style='display: flex; gap: 8px;'>");
            out.println("<input type='text' name='query' placeholder='Enter ID (e.g. SC001)...' class='form-control' required>");
            out.println("<button type='submit' class='btn btn-outline'>Find</button>");
            out.println("</form>");
            out.println("</div>");

            out.println("</div>"); // card
        }

        out.println("</div>"); // container
        out.println(RegistrationServlet.getFooterHtml());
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
}
