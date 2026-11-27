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

@WebServlet("/AdminJobsServlet")
public class AdminJobsServlet extends HttpServlet {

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
                "SELECT JOB_ID, JOB_TITLE, COMPANY_NAME, "
                + "LOCATION, SALARY, EXPERIENCE, "
                + "SKILLS, STATUS, POSTED_DATE "
                + "FROM JOBS1 "
                + "ORDER BY POSTED_DATE DESC";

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

            out.println("<title>Manage Jobs</title>");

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

            out.println(".active {");
            out.println("color: green;");
            out.println("font-weight: bold;");
            out.println("}");

            out.println(".inactive {");
            out.println("color: red;");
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

            // Main container
            out.println("<div class='container'>");

            out.println("<h1>Manage Jobs</h1>");

            out.println("<div class='table-box'>");

            out.println("<table>");

            out.println("<tr>");

            out.println("<th>Job ID</th>");
            out.println("<th>Job Title</th>");
            out.println("<th>Company</th>");
            out.println("<th>Location</th>");
            out.println("<th>Salary</th>");
            out.println("<th>Experience</th>");
            out.println("<th>Skills</th>");
            out.println("<th>Status</th>");
            out.println("<th>Posted Date</th>");
            out.println("<th>Action</th>");

            out.println("</tr>");

            while (rs.next()) {

                int jobId =
                        rs.getInt("JOB_ID");

                String jobTitle =
                        rs.getString("JOB_TITLE");

                String company =
                        rs.getString("COMPANY_NAME");

                String location =
                        rs.getString("LOCATION");

                String salary =
                        rs.getString("SALARY");

                String experience =
                        rs.getString("EXPERIENCE");

                String skills =
                        rs.getString("SKILLS");

                String status =
                        rs.getString("STATUS");

                String postedDate =
                        rs.getString("POSTED_DATE");

                out.println("<tr>");

                out.println("<td>"
                        + jobId
                        + "</td>");

                out.println("<td>"
                        + jobTitle
                        + "</td>");

                out.println("<td>"
                        + company
                        + "</td>");

                out.println("<td>"
                        + location
                        + "</td>");

                out.println("<td>"
                        + salary
                        + "</td>");

                out.println("<td>"
                        + experience
                        + "</td>");

                out.println("<td>"
                        + skills
                        + "</td>");

                if ("Active".equals(status)) {

                    out.println("<td class='active'>");
                    out.println("Active");
                    out.println("</td>");

                } else {

                    out.println("<td class='inactive'>");
                    out.println("Inactive");
                    out.println("</td>");
                }

                out.println("<td>"
                        + postedDate
                        + "</td>");

                out.println("<td>");

                out.println("<form action='UpdateJobStatusServlet' "
                        + "method='post'>");

                out.println("<input type='hidden' "
                        + "name='jobId' "
                        + "value='" + jobId + "'>");

                out.println("<select name='status'>");

                out.println("<option value='Active'"
                        + ("Active".equals(status)
                        ? " selected" : "")
                        + ">Active</option>");

                out.println("<option value='Closed'"
                        + ("Closed".equals(status)
                        ? " selected" : "")
                        + ">Closed</option>");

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

            out.println("<h2>Error loading jobs!</h2>");

            out.println("<p>"
                    + e.getMessage()
                    + "</p>");
        }
    }
}