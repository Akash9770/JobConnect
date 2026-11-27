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

@WebServlet("/ManageApplicationsServlet")
public class ManageApplicationsServlet extends HttpServlet {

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

        // Check Admin
        String accountType =
                (String) session.getAttribute("accountType");

        if (!"Admin".equals(accountType)) {
            out.println("<h2>Access Denied!</h2>");
            out.println("<p>Only Admin can access this page.</p>");
            return;
        }

        String sql =
                "SELECT a.APPLICATION_ID, "
                + "u.FIRST_NAME, "
                + "u.LAST_NAME, "
                + "u.EMAIL, "
                + "j.JOB_TITLE, "
                + "j.COMPANY_NAME, "
                + "a.APPLIED_DATE, "
                + "a.STATUS "
                + "FROM APPLICATIONS a "
                + "JOIN USERS u "
                + "ON a.USER_ID = u.USER_ID "
                + "JOIN JOBS1 j "
                + "ON a.JOB_ID = j.JOB_ID "
                + "ORDER BY a.APPLICATION_ID DESC";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            // =========================
            // HTML START
            // =========================

            out.println("<!DOCTYPE html>");
            out.println("<html>");

            out.println("<head>");

            out.println("<title>Manage Applications</title>");

            out.println("<style>");

            out.println("* {");
            out.println("box-sizing: border-box;");
            out.println("}");

            out.println("body {");
            out.println("margin: 0;");
            out.println("font-family: Arial, sans-serif;");
            out.println("background: #f4f6f9;");
            out.println("}");

            out.println(".navbar {");
            out.println("background: #1f2937;");
            out.println("color: white;");
            out.println("padding: 18px 30px;");
            out.println("display: flex;");
            out.println("justify-content: space-between;");
            out.println("align-items: center;");
            out.println("}");

            out.println(".navbar h2 {");
            out.println("margin: 0;");
            out.println("}");

            out.println(".navbar a {");
            out.println("color: white;");
            out.println("text-decoration: none;");
            out.println("margin-left: 20px;");
            out.println("}");

            out.println(".container {");
            out.println("padding: 30px;");
            out.println("}");

            out.println("h1 {");
            out.println("color: #222;");
            out.println("}");

            out.println(".table-box {");
            out.println("background: white;");
            out.println("padding: 20px;");
            out.println("border-radius: 12px;");
            out.println("box-shadow: 0 3px 10px rgba(0,0,0,0.10);");
            out.println("overflow-x: auto;");
            out.println("}");

            out.println("table {");
            out.println("width: 100%;");
            out.println("border-collapse: collapse;");
            out.println("}");

            out.println("th {");
            out.println("background: #2563eb;");
            out.println("color: white;");
            out.println("padding: 12px;");
            out.println("text-align: left;");
            out.println("}");

            out.println("td {");
            out.println("padding: 12px;");
            out.println("border-bottom: 1px solid #ddd;");
            out.println("}");

            out.println("tr:hover {");
            out.println("background: #f8fafc;");
            out.println("}");

            out.println(".status {");
            out.println("font-weight: bold;");
            out.println("}");

            out.println(".btn {");
            out.println("padding: 7px 12px;");
            out.println("background: #2563eb;");
            out.println("color: white;");
            out.println("border: none;");
            out.println("border-radius: 5px;");
            out.println("cursor: pointer;");
            out.println("}");

            out.println("</style>");

            out.println("</head>");

            out.println("<body>");

            // Navbar
            out.println("<div class='navbar'>");

            out.println("<h2>JobConnect Admin</h2>");

            out.println("<div>");

            out.println("<a href='AdminDashboardServlet'>Dashboard</a>");

            out.println("<a href='ManageUsersServlet'>Users</a>");

            out.println("<a href='AdminJobsServlet'>Jobs</a>");

            out.println("<a href='ManageApplicationsServlet'>Applications</a>");

            out.println("<a href='LogoutServlet'>log out</a>");

            out.println("</div>");

            out.println("</div>");

            // Main
            out.println("<div class='container'>");

            out.println("<h1>Manage Applications</h1>");

            out.println("<div class='table-box'>");

            out.println("<table>");

            out.println("<tr>");

            out.println("<th>Application ID</th>");
            out.println("<th>Candidate</th>");
            out.println("<th>Email</th>");
            out.println("<th>Job Title</th>");
            out.println("<th>Company</th>");
            out.println("<th>Applied Date</th>");
            out.println("<th>Status</th>");
            out.println("<th>Action</th>");

            out.println("</tr>");

            while (rs.next()) {

                int applicationId =
                        rs.getInt("APPLICATION_ID");

                String firstName =
                        rs.getString("FIRST_NAME");

                String lastName =
                        rs.getString("LAST_NAME");

                String email =
                        rs.getString("EMAIL");

                String jobTitle =
                        rs.getString("JOB_TITLE");

                String company =
                        rs.getString("COMPANY_NAME");

                String appliedDate =
                        rs.getString("APPLIED_DATE");

                String status =
                        rs.getString("STATUS");

                out.println("<tr>");

                out.println("<td>"
                        + applicationId
                        + "</td>");

                out.println("<td>"
                        + firstName + " "
                        + (lastName == null ? "" : lastName)
                        + "</td>");

                out.println("<td>"
                        + email
                        + "</td>");

                out.println("<td>"
                        + jobTitle
                        + "</td>");

                out.println("<td>"
                        + company
                        + "</td>");

                out.println("<td>"
                        + appliedDate
                        + "</td>");

                out.println("<td class='status'>"
                        + status
                        + "</td>");

                out.println("<td>");

                out.println("<form action='UpdateApplicationStatusAdminServlet' "
                        + "method='post'>");

                out.println("<input type='hidden' "
                        + "name='applicationId' "
                        + "value='" + applicationId + "'>");

                out.println("<select name='status'>");

                out.println("<option value='Applied'"
                        + ("Applied".equals(status)
                        ? " selected" : "")
                        + ">Applied</option>");

                out.println("<option value='Under Review'"
                        + ("Under Review".equals(status)
                        ? " selected" : "")
                        + ">Under Review</option>");

                out.println("<option value='Shortlisted'"
                        + ("Shortlisted".equals(status)
                        ? " selected" : "")
                        + ">Shortlisted</option>");

                out.println("<option value='Selected'"
                        + ("Selected".equals(status)
                        ? " selected" : "")
                        + ">Selected</option>");

                out.println("<option value='Rejected'"
                        + ("Rejected".equals(status)
                        ? " selected" : "")
                        + ">Rejected</option>");

                out.println("</select>");

                out.println("&nbsp;");

                out.println("<button type='submit' "
                        + "class='btn'>Update</button>");

                out.println("</form>");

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

            out.println("<h2>Error loading applications!</h2>");

            out.println("<p>"
                    + e.getMessage()
                    + "</p>");
        }
    }
}