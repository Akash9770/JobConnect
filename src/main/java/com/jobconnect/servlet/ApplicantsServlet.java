package com.jobconnect.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.jobconnect.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ApplicantsServlet")
public class ApplicantsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.html");
            return;
        }

        // Check recruiter
        String accountType =
                (String) session.getAttribute("accountType");

        if (!"Recruiter".equals(accountType)) {

            out.println("<h2>Access Denied!</h2>");
            out.println("<p>Only recruiters can access this page.</p>");

            return;
        }

        int recruiterId =
                (Integer) session.getAttribute("userId");

        String sql =
                "SELECT a.APPLICATION_ID, "
                + "u.FIRST_NAME, "
                + "u.LAST_NAME, "
                + "u.EMAIL, "
                + "u.PHONE, "
                + "j.JOB_TITLE, "
                + "a.APPLIED_DATE, "
                + "a.STATUS "
                + "FROM APPLICATIONS a "
                + "JOIN USERS u "
                + "ON a.USER_ID = u.USER_ID "
                + "JOIN JOBS1 j "
                + "ON a.JOB_ID = j.JOB_ID "
                + "WHERE j.RECRUITER_ID = ? "
                + "ORDER BY a.APPLIED_DATE DESC";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, recruiterId);

            ResultSet rs =
                    ps.executeQuery();

            // HTML START

            out.println("<!DOCTYPE html>");

            out.println("<html lang='en'>");

            out.println("<head>");

            out.println("<meta charset='UTF-8'>");

            out.println("<meta name='viewport' "
                    + "content='width=device-width, initial-scale=1.0'>");

            out.println("<title>JobConnect - Applicants</title>");

            out.println("<style>");

            out.println("* {");
            out.println("margin: 0;");
            out.println("padding: 0;");
            out.println("box-sizing: border-box;");
            out.println("}");

            out.println("body {");
            out.println("font-family: Arial, sans-serif;");
            out.println("background: #f5f7fb;");
            out.println("}");

            out.println("header {");
            out.println("background: white;");
            out.println("padding: 20px 8%;");
            out.println("display: flex;");
            out.println("justify-content: space-between;");
            out.println("align-items: center;");
            out.println("box-shadow: 0 2px 10px rgba(0,0,0,0.08);");
            out.println("}");

            out.println(".logo {");
            out.println("color: #2563eb;");
            out.println("font-size: 28px;");
            out.println("font-weight: bold;");
            out.println("}");

            out.println("nav a {");
            out.println("text-decoration: none;");
            out.println("color: #333;");
            out.println("margin-left: 20px;");
            out.println("font-weight: bold;");
            out.println("}");

            out.println(".container {");
            out.println("width: 94%;");
            out.println("margin: 40px auto;");
            out.println("}");

            out.println("h1 {");
            out.println("color: #1e3a8a;");
            out.println("margin-bottom: 10px;");
            out.println("}");

            out.println(".subtitle {");
            out.println("color: #666;");
            out.println("margin-bottom: 25px;");
            out.println("}");

            out.println(".table-container {");
            out.println("background: white;");
            out.println("padding: 25px;");
            out.println("border-radius: 10px;");
            out.println("box-shadow: 0 3px 12px rgba(0,0,0,0.08);");
            out.println("overflow-x: auto;");
            out.println("}");

            out.println("table {");
            out.println("width: 100%;");
            out.println("border-collapse: collapse;");
            out.println("}");

            out.println("th {");
            out.println("background: #2563eb;");
            out.println("color: white;");
            out.println("padding: 14px;");
            out.println("text-align: left;");
            out.println("}");

            out.println("td {");
            out.println("padding: 14px;");
            out.println("border-bottom: 1px solid #ddd;");
            out.println("}");

            out.println("tr:hover {");
            out.println("background: #f8fafc;");
            out.println("}");

            out.println(".status {");
            out.println("font-weight: bold;");
            out.println("}");

            out.println(".update-btn {");
            out.println("padding: 8px 14px;");
            out.println("background: #2563eb;");
            out.println("color: white;");
            out.println("border: none;");
            out.println("border-radius: 5px;");
            out.println("cursor: pointer;");
            out.println("}");

            out.println(".empty {");
            out.println("padding: 30px;");
            out.println("text-align: center;");
            out.println("}");

            out.println("</style>");

            out.println("</head>");

            out.println("<body>");

            // HEADER

            out.println("<header>");

            out.println("<div class='logo'>");
            out.println("JobConnect");
            out.println("</div>");

            out.println("<nav>");

            out.println("<a href='RecruiterDashboardServlet'>");
            out.println("Dashboard");
            out.println("</a>");

            out.println("<a href='post-job.html'>");
            out.println("Post Job");
            out.println("</a>");

            out.println("<a href='ManageJobsServlet'>");
            out.println("Manage Jobs");
            out.println("</a>");

            out.println("<a href='ApplicantsServlet'>");
            out.println("Applicants");
            out.println("</a>");

            out.println("<a href='LogoutServlet'>log out</a>");
            out.println("</nav>");

            out.println("</header>");

            // MAIN

            out.println("<div class='container'>");

            out.println("<h1>Applicants</h1>");

            out.println("<p class='subtitle'>");
            out.println("Applicants for your posted jobs");
            out.println("</p>");

            out.println("<div class='table-container'>");

            out.println("<table>");

            out.println("<tr>");

            out.println("<th>Application ID</th>");
            out.println("<th>Candidate Name</th>");
            out.println("<th>Email</th>");
            out.println("<th>Phone</th>");
            out.println("<th>Job Title</th>");
            out.println("<th>Applied Date</th>");
            out.println("<th>Status</th>");
            out.println("<th>Action</th>");

            out.println("</tr>");

            boolean applicantsFound = false;

            while (rs.next()) {

                applicantsFound = true;

                int applicationId =
                        rs.getInt("APPLICATION_ID");

                out.println("<tr>");

                out.println("<td>");
                out.println(applicationId);
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getString("FIRST_NAME")
                        + " "
                        + rs.getString("LAST_NAME"));
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getString("EMAIL"));
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getString("PHONE"));
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getString("JOB_TITLE"));
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getDate("APPLIED_DATE"));
                out.println("</td>");

                out.println("<td class='status'>");
                out.println(rs.getString("STATUS"));
                out.println("</td>");

                // Update status
                out.println("<td>");

                out.println("<form action='UpdateApplicationServlet' "
                        + "method='post'>");

                out.println("<input type='hidden' "
                        + "name='applicationId' "
                        + "value='" + applicationId + "'>");

                out.println("<select name='status'>");

                out.println("<option value='Applied'>Applied</option>");

                out.println("<option value='Under Review'>"
                        + "Under Review</option>");

                out.println("<option value='Shortlisted'>"
                        + "Shortlisted</option>");

                out.println("<option value='Selected'>"
                        + "Selected</option>");

                out.println("<option value='Rejected'>"
                        + "Rejected</option>");

                out.println("</select>");

                out.println("<button type='submit' "
                        + "class='update-btn'>");

                out.println("Update");

                out.println("</button>");

                out.println("</form>");

                out.println("</td>");

                out.println("</tr>");
            }

            if (!applicantsFound) {

                out.println("<tr>");

                out.println("<td colspan='8' class='empty'>");

                out.println("<h3>No Applicants Found</h3>");

                out.println("<p>");
                out.println("No candidates have applied to your jobs yet.");
                out.println("</p>");

                out.println("</td>");

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("</div>");

            out.println("</div>");

            out.println("</body>");

            out.println("</html>");

            rs.close();

            ps.close();

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

            out.println("<h2>Error loading applicants!</h2>");

            out.println("<p>");
            out.println(e.getMessage());
            out.println("</p>");
        }
    }
}