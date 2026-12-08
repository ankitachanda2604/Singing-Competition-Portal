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
 * FilterServlet
 * Phase 3 (CLO3) & Phase 4 (CLO3) Implementation.
 * 
 * Handles HTTP GET requests to "/filter".
 * Filters participants dynamically based on singing category (Solo, Duet, Classical, Western, Folk)
 * and renders filtered results with category-specific count.
 */
@WebServlet(name = "FilterServlet", urlPatterns = {"/filter"})
public class FilterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String category = request.getParameter("category");
        if (category == null || category.trim().isEmpty()) {
            category = "All";
        }
        category = category.trim();

        List<Participant> results = ParticipantStore.filterByCategory(category);
        int total = ParticipantStore.getTotalCount();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Filtered by " + escapeHtml(category) + " | Singing Competition</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println(RegistrationServlet.getNavigationHtml("participants"));

        out.println("<div class='container' style='max-width: 1050px; margin: 40px auto; padding: 20px;'>");

        // Header
        out.println("<div style='display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; margin-bottom: 25px;'>");
        out.println("<div>");
        out.println("<h1 style='color: #1e1b4b; font-size: 26px; margin-bottom: 5px;'>Category Filter: <span class='badge badge-category'>" + escapeHtml(category) + "</span></h1>");
        out.println("<p style='color: #6b7280; font-size: 15px;'>Showing <strong>" + results.size() + "</strong> participants of " + total + " total registrations</p>");
        out.println("</div>");
        out.println("<div style='display: flex; gap: 8px;'>");
        out.println("<a href='participants' class='btn btn-outline'>Clear Filter</a>");
        out.println("<a href='dashboard' class='btn btn-secondary'>Category Summary</a>");
        out.println("</div>");
        out.println("</div>");

        // Quick Category Switcher Tabs
        out.println("<div style='display: flex; gap: 8px; flex-wrap: wrap; margin-bottom: 20px;'>");
        String[] cats = {"All", "Solo", "Duet", "Classical", "Western", "Folk"};
        for (String c : cats) {
            String activeClass = c.equalsIgnoreCase(category) ? "btn btn-primary" : "btn btn-outline";
            int count = c.equals("All") ? total : ParticipantStore.getCountByCategory(c);
            out.println("<a href='filter?category=" + c + "' class='" + activeClass + "' style='font-size: 13px; padding: 6px 14px;'>" + c + " (" + count + ")</a>");
        }
        out.println("</div>");

        // Results
        if (results.isEmpty()) {
            out.println("<div class='card' style='text-align: center; padding: 45px;'>");
            out.println("<h3 style='color: #4b5563;'>No participants registered in \"" + escapeHtml(category) + "\" yet.</h3>");
            out.println("<p style='color: #6b7280; margin: 15px 0;'>Be the first to enter this category.</p>");
            out.println("<a href='registration.html' class='btn btn-primary'>Register in " + escapeHtml(category) + "</a>");
            out.println("</div>");
        } else {
            out.println("<div class='card' style='padding: 0; overflow-x: auto;'>");
            out.println("<table class='data-table'>");
            out.println("<thead>");
            out.println("<tr>");
            out.println("<th>Reg ID</th>");
            out.println("<th>Name</th>");
            out.println("<th>Category</th>");
            out.println("<th>Age / Gender</th>");
            out.println("<th>Email & Phone</th>");
            out.println("<th>Performance Language & Style</th>");
            out.println("</tr>");
            out.println("</thead>");
            out.println("<tbody>");

            for (Participant p : results) {
                out.println("<tr>");
                out.println("<td><span class='badge badge-id'>" + escapeHtml(p.getRegistrationId()) + "</span></td>");
                out.println("<td><strong>" + escapeHtml(p.getName()) + "</strong></td>");
                out.println("<td><span class='badge badge-category badge-" + p.getCategory().toLowerCase() + "'>" + escapeHtml(p.getCategory()) + "</span></td>");
                out.println("<td>" + p.getAge() + " yrs (" + escapeHtml(p.getGender()) + ")</td>");
                out.println("<td>" + escapeHtml(p.getEmail()) + "<br><small style='color: #6b7280;'>" + escapeHtml(p.getPhone()) + "</small></td>");
                out.println("<td>" + escapeHtml(p.getLanguage()) + " &bull; " + escapeHtml(p.getSongType()) + "</td>");
                out.println("</tr>");
            }

            out.println("</tbody>");
            out.println("</table>");
            out.println("</div>");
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
