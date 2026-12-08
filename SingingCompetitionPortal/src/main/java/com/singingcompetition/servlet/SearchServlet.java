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
 * SearchServlet
 * Phase 3 (CLO3) Implementation.
 * 
 * Handles HTTP GET requests to "/search".
 * Reads search query parameter ("query"), executes case-insensitive lookup
 * against Registration ID or Participant Name in the ArrayList, and renders
 * dynamic search results table or a polite "No participant found" message.
 */
@WebServlet(name = "SearchServlet", urlPatterns = {"/search"})
public class SearchServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String query = request.getParameter("query");
        if (query == null) query = "";
        query = query.trim();

        List<Participant> results = ParticipantStore.search(query);

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Search Results | Singing Competition</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println(RegistrationServlet.getNavigationHtml("participants"));

        out.println("<div class='container' style='max-width: 1000px; margin: 40px auto; padding: 20px;'>");
        
        // Header
        out.println("<div style='margin-bottom: 25px;'>");
        out.println("<h1 style='color: #1e1b4b; font-size: 26px; margin-bottom: 5px;'>Participant Search Results</h1>");
        out.println("<p style='color: #6b7280; font-size: 15px;'>Query: <strong>\"" + escapeHtml(query) + "\"</strong> &bull; Matches Found: <strong>" + results.size() + "</strong></p>");
        out.println("</div>");

        // Repeat Search Bar
        out.println("<div class='card' style='padding: 15px; margin-bottom: 25px;'>");
        out.println("<form action='search' method='get' style='display: flex; gap: 10px;'>");
        out.println("<input type='text' name='query' value='" + escapeHtml(query) + "' placeholder='Search by ID or Name...' class='form-control' style='flex: 1;' required>");
        out.println("<button type='submit' class='btn btn-primary'>Search Again</button>");
        out.println("<a href='participants' class='btn btn-outline'>View All</a>");
        out.println("</form>");
        out.println("</div>");

        // Check if empty or no results
        if (results.isEmpty()) {
            out.println("<div class='card' style='text-align: center; padding: 45px; border-top: 4px solid #f59e0b;'>");
            out.println("<div style='font-size: 40px; color: #f59e0b; margin-bottom: 10px;'>&#128269;</div>");
            out.println("<h3 style='color: #92400e; font-size: 22px; margin-bottom: 10px;'>No participant found.</h3>");
            out.println("<p style='color: #6b7280; max-width: 500px; margin: 0 auto 20px;'>No records matched your search term \"" + escapeHtml(query) + "\". Please verify the Registration ID (e.g. SC001) or participant name and try again.</p>");
            out.println("<div style='display: flex; gap: 10px; justify-content: center;'>");
            out.println("<a href='participants' class='btn btn-secondary'>View Complete List</a>");
            out.println("<a href='registration.html' class='btn btn-primary'>Register Participant</a>");
            out.println("</div>");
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
            out.println("<th>Contact Email</th>");
            out.println("<th>Phone</th>");
            out.println("<th>Song Genre</th>");
            out.println("</tr>");
            out.println("</thead>");
            out.println("<tbody>");

            for (Participant p : results) {
                out.println("<tr>");
                out.println("<td><span class='badge badge-id'>" + escapeHtml(p.getRegistrationId()) + "</span></td>");
                out.println("<td><strong>" + escapeHtml(p.getName()) + "</strong></td>");
                out.println("<td><span class='badge badge-category badge-" + p.getCategory().toLowerCase() + "'>" + escapeHtml(p.getCategory()) + "</span></td>");
                out.println("<td>" + p.getAge() + " (" + escapeHtml(p.getGender()) + ")</td>");
                out.println("<td>" + escapeHtml(p.getEmail()) + "</td>");
                out.println("<td>" + escapeHtml(p.getPhone()) + "</td>");
                out.println("<td>" + escapeHtml(p.getSongType()) + "</td>");
                out.println("</tr>");
            }

            out.println("</tbody>");
            out.println("</table>");
            out.println("</div>");
        }

        out.println("<div style='margin-top: 25px;'>");
        out.println("<a href='participants' class='btn btn-outline'>&larr; Back to All Participants</a>");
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
