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

@WebServlet(name = "DownloadReportServlet", urlPatterns = {"/download-report"})
public class DownloadReportServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get all registered participants
        List<Participant> participants =
                ParticipantStore.getAllParticipants();

        // Tell the browser to download a CSV file
        response.setContentType("text/csv; charset=UTF-8");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=\"Participants_Report.csv\""
        );

        PrintWriter out = response.getWriter();

        // UTF-8 BOM helps Excel display text correctly
        out.write('\uFEFF');

        // CSV column headings
        out.println(
                "Registration ID,Name,Age,Gender,Email,Phone,Address," +
                "Category,Experience,Language,Song Type,Registration Time"
        );

        // Write each participant as one row
        for (Participant p : participants) {
            out.println(
                    csv(p.getRegistrationId()) + "," +
                    csv(p.getName()) + "," +
                    p.getAge() + "," +
                    csv(p.getGender()) + "," +
                    csv(p.getEmail()) + "," +
                    csv(p.getPhone()) + "," +
                    csv(p.getAddress()) + "," +
                    csv(p.getCategory()) + "," +
                    csv(p.getExperience()) + "," +
                    csv(p.getLanguage()) + "," +
                    csv(p.getSongType()) + "," +
                    csv(p.getRegistrationTime())
            );
        }

        out.flush();
    }

    // Escape CSV values safely, including commas and quotation marks
    private String csv(String value) {
        if (value == null) {
            value = "";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}