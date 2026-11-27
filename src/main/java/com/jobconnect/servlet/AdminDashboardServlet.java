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

@WebServlet("/AdminDashboardServlet")
public class AdminDashboardServlet extends HttpServlet {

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

        int totalUsers = 0;
        int totalJobSeekers = 0;
        int totalRecruiters = 0;
        int totalJobs = 0;
        int totalApplications = 0;
        int pendingApplications = 0;

        try {

            Connection con = DBConnection.getConnection();

            // Total Users
            String sql1 =
                    "SELECT COUNT(*) FROM USERS";

            PreparedStatement ps1 =
                    con.prepareStatement(sql1);

            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {
                totalUsers = rs1.getInt(1);
            }

            rs1.close();
            ps1.close();

            // Total Job Seekers
            String sql2 =
                    "SELECT COUNT(*) FROM USERS "
                    + "WHERE ACCOUNT_TYPE = 'Job Seeker'";

            PreparedStatement ps2 =
                    con.prepareStatement(sql2);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                totalJobSeekers = rs2.getInt(1);
            }

            rs2.close();
            ps2.close();

            // Total Recruiters
            String sql3 =
                    "SELECT COUNT(*) FROM USERS "
                    + "WHERE ACCOUNT_TYPE = 'Recruiter'";

            PreparedStatement ps3 =
                    con.prepareStatement(sql3);

            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {
                totalRecruiters = rs3.getInt(1);
            }

            rs3.close();
            ps3.close();

            // Total Jobs
            String sql4 =
                    "SELECT COUNT(*) FROM JOBS1";

            PreparedStatement ps4 =
                    con.prepareStatement(sql4);

            ResultSet rs4 = ps4.executeQuery();

            if (rs4.next()) {
                totalJobs = rs4.getInt(1);
            }

            rs4.close();
            ps4.close();

            // Total Applications
            String sql5 =
                    "SELECT COUNT(*) FROM APPLICATIONS";

            PreparedStatement ps5 =
                    con.prepareStatement(sql5);

            ResultSet rs5 = ps5.executeQuery();

            if (rs5.next()) {
                totalApplications = rs5.getInt(1);
            }

            rs5.close();
            ps5.close();

            // Pending Applications
            String sql6 =
                    "SELECT COUNT(*) FROM APPLICATIONS "
                    + "WHERE STATUS IN ('Applied', 'Under Review')";

            PreparedStatement ps6 =
                    con.prepareStatement(sql6);

            ResultSet rs6 = ps6.executeQuery();

            if (rs6.next()) {
                pendingApplications = rs6.getInt(1);
            }

            rs6.close();
            ps6.close();

            con.close();

            // =========================
            // HTML START
            // =========================

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");

            out.println("<title>Admin Dashboard</title>");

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
            out.println("background:  #1f2937;");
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

            out.println(".container h1 {");
            out.println("color: #222;");
            out.println("}");

            out.println(".cards {");
            out.println("display: grid;");
            out.println("grid-template-columns: repeat(3, 1fr);");
            out.println("gap: 20px;");
            out.println("margin-top: 25px;");
            out.println("}");

            out.println(".card {");
            out.println("background: white;");
            out.println("padding: 25px;");
            out.println("border-radius: 12px;");
            out.println("box-shadow: 0 3px 10px rgba(0,0,0,0.10);");
            out.println("}");

            out.println(".card h3 {");
            out.println("margin: 0 0 10px 0;");
            out.println("color: #555;");
            out.println("}");

            out.println(".number {");
            out.println("font-size: 32px;");
            out.println("font-weight: bold;");
            out.println("color: #2563eb;");
            out.println("}");

            out.println(".actions {");
            out.println("margin-top: 35px;");
            out.println("}");

            out.println(".btn {");
            out.println("display: inline-block;");
            out.println("padding: 12px 20px;");
            out.println("margin-right: 10px;");
            out.println("background: #2563eb;");
            out.println("color: white;");
            out.println("text-decoration: none;");
            out.println("border-radius: 6px;");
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

            // Container
            out.println("<div class='container'>");

            out.println("<h1>Admin Dashboard</h1>");

            out.println("<p>Welcome Admin!</p>");

            // Cards
            out.println("<div class='cards'>");

            out.println("<div class='card'>");
            out.println("<h3>Total Users</h3>");
            out.println("<div class='number'>" + totalUsers + "</div>");
            out.println("</div>");

            out.println("<div class='card'>");
            out.println("<h3>Job Seekers</h3>");
            out.println("<div class='number'>" + totalJobSeekers + "</div>");
            out.println("</div>");

            out.println("<div class='card'>");
            out.println("<h3>Recruiters</h3>");
            out.println("<div class='number'>" + totalRecruiters + "</div>");
            out.println("</div>");

            out.println("<div class='card'>");
            out.println("<h3>Total Jobs</h3>");
            out.println("<div class='number'>" + totalJobs + "</div>");
            out.println("</div>");

            out.println("<div class='card'>");
            out.println("<h3>Total Applications</h3>");
            out.println("<div class='number'>" + totalApplications + "</div>");
            out.println("</div>");

            out.println("<div class='card'>");
            out.println("<h3>Pending Applications</h3>");
            out.println("<div class='number'>" + pendingApplications + "</div>");
            out.println("</div>");

            out.println("</div>");

            // Action buttons
            out.println("<div class='actions'>");

            out.println("<a class='btn' href='ManageUsersServlet'>");
            out.println("Manage Users");
            out.println("</a>");

            out.println("<a class='btn' href='AdminJobsServlet'>");
            out.println("Manage Jobs");
            out.println("</a>");

            out.println("<a class='btn' href='ManageApplicationsServlet'>");
            out.println("Manage Applications");
            out.println("</a>");

            out.println("</div>");

            out.println("</div>");

            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {

            e.printStackTrace();

            out.println("<h2>Admin Dashboard Error!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}