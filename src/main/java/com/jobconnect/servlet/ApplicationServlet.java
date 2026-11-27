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

@WebServlet("/ApplicationServlet")
public class ApplicationServlet extends HttpServlet {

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

        int userId = (Integer) session.getAttribute("userId");

        String firstName =
                (String) session.getAttribute("firstName");

        String sql =
                "SELECT a.APPLICATION_ID, "
                + "j.JOB_TITLE, "
                + "j.COMPANY_NAME, "
                + "j.LOCATION, "
                + "a.APPLIED_DATE, "
                + "a.STATUS "
                + "FROM APPLICATIONS a "
                + "JOIN JOBS1 j "
                + "ON a.JOB_ID = j.JOB_ID "
                + "WHERE a.USER_ID = ? "
                + "ORDER BY a.APPLIED_DATE DESC";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            // HTML START
            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");

            out.println("<head>");

            out.println("<meta charset='UTF-8'>");

            out.println("<meta name='viewport' "
                    + "content='width=device-width, initial-scale=1.0'>");

            out.println("<title>JobConnect - My Applications</title>");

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
            out.println("width: 84%;");
            out.println("margin: 40px auto;");
            out.println("}");

            out.println("h1 {");
            out.println("color: #1e3a8a;");
            out.println("margin-bottom: 10px;");
            out.println("}");

            out.println(".subtitle {");
            out.println("margin-bottom: 25px;");
            out.println("color: #666;");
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

            out.println(".back-btn {");
            out.println("display: inline-block;");
            out.println("margin-top: 25px;");
            out.println("padding: 12px 20px;");
            out.println("background: #2563eb;");
            out.println("color: white;");
            out.println("text-decoration: none;");
            out.println("border-radius: 5px;");
            out.println("}");

            out.println("</style>");

            out.println("</head>");

            out.println("<body>");

            // Header
            out.println("<header>");

            out.println("<div class='logo'>");
            out.println("JobConnect");
            out.println("</div>");

            out.println("<nav>");

            out.println("<a href='JobSeekerDashboardServlet'>Dashboard</a>");

            out.println("<a href='jobs.html'>Jobs</a>");

            out.println("<a href='ApplicationServlet'>Applications</a>");

            out.println("<a href='LogoutServlet'>log out</a>");

            out.println("</nav>");

            out.println("</header>");

            // Main
            out.println("<div class='container'>");

            out.println("<h1>My Applications</h1>");

            out.println("<p class='subtitle'>");
            out.println("Welcome, " + firstName
                    + "! Here are your job applications.");
            out.println("</p>");

            out.println("<div class='table-container'>");

            out.println("<table>");

            out.println("<tr>");

            out.println("<th>Application ID</th>");
            out.println("<th>Job Title</th>");
            out.println("<th>Company</th>");
            out.println("<th>Location</th>");
            out.println("<th>Applied Date</th>");
            out.println("<th>Status</th>");

            out.println("</tr>");

            boolean hasApplications = false;

            while (rs.next()) {

                hasApplications = true;

                out.println("<tr>");

                out.println("<td>"
                        + rs.getInt("APPLICATION_ID")
                        + "</td>");

                out.println("<td>"
                        + rs.getString("JOB_TITLE")
                        + "</td>");

                out.println("<td>"
                        + rs.getString("COMPANY_NAME")
                        + "</td>");

                out.println("<td>"
                        + rs.getString("LOCATION")
                        + "</td>");

                out.println("<td>"
                        + rs.getDate("APPLIED_DATE")
                        + "</td>");

                out.println("<td class='status'>"
                        + rs.getString("STATUS")
                        + "</td>");

                out.println("</tr>");
            }

            if (!hasApplications) {

                out.println("<tr>");

                out.println("<td colspan='6'>");
                out.println("You have not applied for any jobs yet.");
                out.println("</td>");

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("</div>");

            out.println("<a class='back-btn' "
                    + "href='JobSeekerDashboardServlet'>");
            out.println("Back to Dashboard");
            out.println("</a>");

            out.println("</div>");

            out.println("</body>");

            out.println("</html>");

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

            out.println("<h2>Error loading applications!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}