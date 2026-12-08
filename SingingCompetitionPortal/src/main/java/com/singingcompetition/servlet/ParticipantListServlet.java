package com.singingcompetition.servlet;

import com.singingcompetition.model.Participant;
import com.singingcompetition.store.ParticipantStore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * ParticipantListServlet
 * Phase 2 (CLO2) & Phase 3 (CLO3) Implementation.
 * 
 * Handles HTTP GET requests to "/participants".
 * Retrieves all registered participants from in-memory ArrayList via ParticipantStore
 * and generates a structured dynamic HTML table with embedded search & filter controls.
 */
@WebServlet(name = "ParticipantListServlet", urlPatterns = {"/participants"})
public class ParticipantListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        List<Participant> list = ParticipantStore.getAllParticipants();
        int total = list.size();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Registered Participants | Singing Competition</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println(RegistrationServlet.getNavigationHtml("participants"));

        out.println("<div class='container' style='max-width: 1100px; margin: 40px auto; padding: 20px;'>");

        // Download Report Button
        out.println("<div style='margin-bottom: 20px; text-align: right;'>");
        out.println("<a href='download-report' class='btn btn-primary'>");
        out.println("&#128229; Download Report (CSV)");
        out.println("</a>");
        out.println("</div>");

        // Header and Summary
        out.println("<div style='display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; margin-bottom: 25px;'>");
        out.println("<div>");
        out.println("<h1 style='color: #1e1b4b; font-size: 28px; margin-bottom: 5px;'>Participant Management Directory</h1>");
        out.println("<p style='color: #6b7280; font-size: 15px;'>Demonstrating HTTP GET retrieval and dynamic HTML table rendering from ArrayList</p>");
        out.println("</div>");
        out.println("<div style='background: #e0e7ff; color: #3730a3; padding: 10px 20px; border-radius: 8px; font-weight: bold;'>");
        out.println("Total Registered: " + total);
        out.println("</div>");
        out.println("</div>");

        // Interactive Toolbar: Search & Category Filter (both using GET)
        out.println("<div class='card' style='padding: 20px; margin-bottom: 25px; background: #f8fafc;'>");
        out.println("<div style='display: flex; gap: 20px; flex-wrap: wrap; align-items: center; justify-content: space-between;'>");

        // Search Form (GET /search)
        out.println("<form action='search' method='get' style='display: flex; gap: 8px; flex: 1; min-width: 280px;'>");
        out.println("<input type='text' name='query' placeholder='Search by ID (e.g. SC001) or Name...' class='form-control' style='flex: 1;' required>");
        out.println("<button type='submit' class='btn btn-primary'>Search (GET)</button>");
        out.println("</form>");

        // Filter Form (GET /filter)
        out.println("<form action='filter' method='get' style='display: flex; gap: 8px; align-items: center;'>");
        out.println("<label for='category-select' style='font-weight: 600; color: #374151;'>Filter:</label>");
        out.println("<select name='category' id='category-select' class='form-control' style='width: 170px;'>");
        out.println("<option value='All'>All Categories</option>");
        out.println("<option value='Solo'>Solo</option>");
        out.println("<option value='Duet'>Duet</option>");
        out.println("<option value='Classical'>Classical</option>");
        out.println("<option value='Western'>Western</option>");
        out.println("<option value='Folk'>Folk</option>");
        out.println("</select>");
        out.println("<button type='submit' class='btn btn-secondary'>Apply</button>");
        out.println("</form>");

        out.println("</div>");
        out.println("</div>");

        // Data Table or Empty State
        if (list.isEmpty()) {
            out.println("<div class='card' style='text-align: center; padding: 50px;'>");
            out.println("<div style='font-size: 40px; color: #9ca3af; margin-bottom: 10px;'>&#9835;</div>");
            out.println("<h3 style='color: #4b5563;'>No registrations available.</h3>");
            out.println("<p style='color: #6b7280; margin: 15px 0;'>Be the first vocalist to register for the national competition.</p>");
            out.println("<a href='registration.html' class='btn btn-primary'>Register Now (POST)</a>");
            out.println("</div>");
        } else {
            out.println("<div class='card' style='padding: 0; overflow-x: auto;'>");
            out.println("<table class='data-table'>");
            out.println("<thead>");
            out.println("<tr>");
            out.println("<th>Reg ID</th>");
            out.println("<th>Participant Name</th>");
            out.println("<th>Category</th>");
            out.println("<th>Age / Gender</th>");
            out.println("<th>Contact Details</th>");
            out.println("<th>Song Genre / Language</th>");
            out.println("<th>Time Registered</th>");
            out.println("</tr>");
            out.println("</thead>");
            out.println("<tbody>");

            for (Participant p : list) {
                out.println("<tr>");
                out.println("<td><span class='badge badge-id'>" + escapeHtml(p.getRegistrationId()) + "</span></td>");
                out.println("<td><strong>" + escapeHtml(p.getName()) + "</strong><br><small style='color: #6b7280;'>" + escapeHtml(p.getExperience()) + "</small></td>");
                out.println("<td><span class='badge badge-category badge-" + p.getCategory().toLowerCase() + "'>" + escapeHtml(p.getCategory()) + "</span></td>");
                out.println("<td>" + p.getAge() + " yrs <br><small style='color: #6b7280;'>" + escapeHtml(p.getGender()) + "</small></td>");
                out.println("<td><div style='font-size: 13px;'>" + escapeHtml(p.getEmail()) + "</div><div style='font-size: 12px; color: #6b7280;'>" + escapeHtml(p.getPhone()) + "</div></td>");
                out.println("<td><div style='font-weight: 500;'>" + escapeHtml(p.getSongType()) + "</div><small style='color: #6b7280;'>" + escapeHtml(p.getLanguage()) + "</small></td>");
                out.println("<td style='font-size: 13px; color: #4b5563;'>" + (p.getRegistrationTime() != null ? p.getRegistrationTime() : "N/A") + "</td>");
                out.println("</tr>");
            }

            out.println("</tbody>");
            out.println("</table>");
            out.println("</div>");
        }

        // Action links
        out.println("<div style='margin-top: 25px; display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 10px;'>");
        out.println("<div><a href='dashboard' class='btn btn-outline'>&larr; View Category Summary Dashboard</a></div>");
        out.println("<div><a href='registration.html' class='btn btn-primary'>+ Register New Participant</a></div>");
        out.println("</div>");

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
