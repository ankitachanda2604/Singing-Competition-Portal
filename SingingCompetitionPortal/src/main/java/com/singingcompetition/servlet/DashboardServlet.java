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
import java.util.List;

/**
 * DashboardServlet
 * Phase 4 (CLO3) Implementation: Data Processing, Counting, and Summary Analytics.
 * 
 * Handles HTTP GET requests to "/dashboard".
 * Aggregates statistics dynamically from in-memory ArrayList data:
 * - Total registration count
 * - Category-wise breakdown (Solo, Duet, Classical, Western, Folk)
 * - Category percentage shares
 * - Recent registrations table
 * Satisfies the requirement that numbers are calculated dynamically from data, not hardcoded.
 */
@WebServlet(name = "DashboardServlet", urlPatterns = {"/dashboard"})
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Check if organizer is logged in via HttpSession
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String loggedInUser = (String) session.getAttribute("loggedInUser");

        // 1. Compute dynamic counts from in-memory store
        int total = ParticipantStore.getTotalCount();
        int soloCount = ParticipantStore.getCountByCategory("Solo");
        int duetCount = ParticipantStore.getCountByCategory("Duet");
        int classicalCount = ParticipantStore.getCountByCategory("Classical");
        int westernCount = ParticipantStore.getCountByCategory("Western");
        int folkCount = ParticipantStore.getCountByCategory("Folk");

        // Compute percentages (guarded against division by zero)
        int soloPct = total > 0 ? (soloCount * 100) / total : 0;
        int duetPct = total > 0 ? (duetCount * 100) / total : 0;
        int classicalPct = total > 0 ? (classicalCount * 100) / total : 0;
        int westernPct = total > 0 ? (westernCount * 100) / total : 0;
        int folkPct = total > 0 ? (folkCount * 100) / total : 0;

        List<Participant> all = ParticipantStore.getAllParticipants();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Organizer Dashboard | Singing Competition</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println(RegistrationServlet.getNavigationHtml("dashboard"));

        out.println("<div class='container' style='max-width: 1100px; margin: 40px auto; padding: 20px;'>");

        // Dashboard Header with Organizer details and Logout button
        out.println("<div style='display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; margin-bottom: 25px; gap: 15px;'>");
        out.println("<div>");
        out.println("<h1 style='color: #1e1b4b; font-size: 28px; margin-bottom: 4px;'>Organizer Dashboard</h1>");
        out.println("<p style='color: #6b7280; font-size: 14px;'>Logged in as: <strong>" + escapeHtml(loggedInUser) + "</strong></p>");
        out.println("</div>");
        out.println("<div style='display: flex; gap: 10px;'>");
        out.println("<a href='participants' class='btn btn-outline'>View All Directory</a>");
        out.println("<a href='logout' class='btn btn-primary' style='background: #dc2626;'>Logout</a>");
        out.println("</div>");
        out.println("</div>");

        // Top Metrics Grid
        out.println("<div class='dashboard-grid'>");

        // Total Count Card
        out.println("<div class='stat-card stat-total'>");
        out.println("<div class='stat-label'>Total Registrations</div>");
        out.println("<div class='stat-number'>" + total + "</div>");
        out.println("<div class='stat-desc'>Active registered vocalists</div>");
        out.println("<div style='margin-top: 15px;'><a href='participants' class='btn btn-outline btn-sm'>View All &rarr;</a></div>");
        out.println("</div>");

        // Solo Card
        out.println("<div class='stat-card stat-solo'>");
        out.println("<div class='stat-label'>Solo Vocals</div>");
        out.println("<div class='stat-number'>" + soloCount + "</div>");
        out.println("<div class='stat-desc'>" + soloPct + "% of total participants</div>");
        out.println("<div style='margin-top: 15px;'><a href='filter?category=Solo' class='btn btn-outline btn-sm'>View Solo &rarr;</a></div>");
        out.println("</div>");

        // Duet Card
        out.println("<div class='stat-card stat-duet'>");
        out.println("<div class='stat-label'>Duet Pairs</div>");
        out.println("<div class='stat-number'>" + duetCount + "</div>");
        out.println("<div class='stat-desc'>" + duetPct + "% of total participants</div>");
        out.println("<div style='margin-top: 15px;'><a href='filter?category=Duet' class='btn btn-outline btn-sm'>View Duet &rarr;</a></div>");
        out.println("</div>");

        // Classical Card
        out.println("<div class='stat-card stat-classical'>");
        out.println("<div class='stat-label'>Classical / Raga</div>");
        out.println("<div class='stat-number'>" + classicalCount + "</div>");
        out.println("<div class='stat-desc'>" + classicalPct + "% of total participants</div>");
        out.println("<div style='margin-top: 15px;'><a href='filter?category=Classical' class='btn btn-outline btn-sm'>View Classical &rarr;</a></div>");
        out.println("</div>");

        // Western Card
        out.println("<div class='stat-card stat-western'>");
        out.println("<div class='stat-label'>Western / Pop</div>");
        out.println("<div class='stat-number'>" + westernCount + "</div>");
        out.println("<div class='stat-desc'>" + westernPct + "% of total participants</div>");
        out.println("<div style='margin-top: 15px;'><a href='filter?category=Western' class='btn btn-outline btn-sm'>View Western &rarr;</a></div>");
        out.println("</div>");

        // Folk Card
        out.println("<div class='stat-card stat-folk'>");
        out.println("<div class='stat-label'>Traditional Folk</div>");
        out.println("<div class='stat-number'>" + folkCount + "</div>");
        out.println("<div class='stat-desc'>" + folkPct + "% of total participants</div>");
        out.println("<div style='margin-top: 15px;'><a href='filter?category=Folk' class='btn btn-outline btn-sm'>View Folk &rarr;</a></div>");
        out.println("</div>");

        out.println("</div>"); // dashboard-grid

        // Category Distribution Bar Card
        out.println("<div class='card' style='padding: 25px; margin-top: 30px;'>");
        out.println("<h3 style='color: #1f2937; margin-bottom: 20px;'>Category Distribution Summary</h3>");
        out.println("<div class='progress-section'>");
        
        printProgressBar(out, "Solo Singing", soloCount, soloPct, "#4f46e5");
        printProgressBar(out, "Duet Singing", duetCount, duetPct, "#8b5cf6");
        printProgressBar(out, "Classical Singing", classicalCount, classicalPct, "#059669");
        printProgressBar(out, "Western Singing", westernCount, westernPct, "#0284c7");
        printProgressBar(out, "Folk Singing", folkCount, folkPct, "#d97706");

        out.println("</div>");
        out.println("</div>");

        // Recent Registrations Preview
        out.println("<div class='card' style='padding: 25px; margin-top: 30px;'>");
        out.println("<div style='display: flex; justify-content: space-between; align-items: center; margin-bottom: 15px;'>");
        out.println("<h3 style='color: #1f2937; margin: 0;'>Recent Participant Submissions</h3>");
        out.println("<a href='participants' class='btn btn-secondary btn-sm'>View Full Directory</a>");
        out.println("</div>");

        if (all.isEmpty()) {
            out.println("<p style='color: #6b7280;'>No registrations stored currently.</p>");
        } else {
            out.println("<div style='overflow-x: auto;'>");
            out.println("<table class='data-table'>");
            out.println("<thead><tr><th>ID</th><th>Name</th><th>Category</th><th>Email</th><th>Phone</th></tr></thead>");
            out.println("<tbody>");
            int displayCount = Math.min(all.size(), 5);
            for (int i = 0; i < displayCount; i++) {
                Participant p = all.get(i);
                out.println("<tr>");
                out.println("<td><span class='badge badge-id'>" + escapeHtml(p.getRegistrationId()) + "</span></td>");
                out.println("<td><strong>" + escapeHtml(p.getName()) + "</strong></td>");
                out.println("<td><span class='badge badge-category badge-" + p.getCategory().toLowerCase() + "'>" + escapeHtml(p.getCategory()) + "</span></td>");
                out.println("<td>" + escapeHtml(p.getEmail()) + "</td>");
                out.println("<td>" + escapeHtml(p.getPhone()) + "</td>");
                out.println("</tr>");
            }
            out.println("</tbody>");
            out.println("</table>");
            out.println("</div>");
        }
        out.println("</div>");

        out.println("</div>"); // container
        out.println(RegistrationServlet.getFooterHtml());
        out.println("</body>");
        out.println("</html>");
    }

    private void printProgressBar(PrintWriter out, String title, int count, int pct, String color) {
        out.println("<div style='margin-bottom: 15px;'>");
        out.println("<div style='display: flex; justify-content: space-between; font-size: 14px; font-weight: 600; margin-bottom: 6px; color: #374151;'>");
        out.println("<span>" + title + " (" + count + " entries)</span>");
        out.println("<span>" + pct + "%</span>");
        out.println("</div>");
        out.println("<div style='width: 100%; height: 10px; background: #e5e7eb; border-radius: 999px; overflow: hidden;'>");
        out.println("<div style='width: " + pct + "%; height: 100%; background: " + color + "; border-radius: 999px;'></div>");
        out.println("</div>");
        out.println("</div>");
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
