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

@WebServlet("/RecruiterDashboardServlet")
public class RecruiterDashboardServlet extends HttpServlet {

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

        String accountType =
                (String) session.getAttribute("accountType");

        // Only Recruiter can access
        if (!"Recruiter".equals(accountType)) {

            out.println("<h2>Access Denied!</h2>");
            out.println("<p>Only recruiters can access this page.</p>");

            return;
        }

        int recruiterId =
                (Integer) session.getAttribute("userId");

        String firstName =
                (String) session.getAttribute("firstName");

        int totalJobs = 0;
        int activeJobs = 0;
        int totalApplicants = 0;
        int selectedCandidates = 0;

        try {

            Connection con =
                    DBConnection.getConnection();

            // --------------------------------
            // 1. Total Jobs
            // --------------------------------

            String sql1 =
                    "SELECT COUNT(*) "
                    + "FROM JOBS1 "
                    + "WHERE RECRUITER_ID = ?";

            PreparedStatement ps1 =
                    con.prepareStatement(sql1);

            ps1.setInt(1, recruiterId);

            ResultSet rs1 =
                    ps1.executeQuery();

            if (rs1.next()) {

                totalJobs =
                        rs1.getInt(1);
            }

            rs1.close();
            ps1.close();


            // --------------------------------
            // 2. Active Jobs
            // --------------------------------

            String sql2 =
                    "SELECT COUNT(*) "
                    + "FROM JOBS1 "
                    + "WHERE RECRUITER_ID = ? "
                    + "AND STATUS = 'Active'";

            PreparedStatement ps2 =
                    con.prepareStatement(sql2);

            ps2.setInt(1, recruiterId);

            ResultSet rs2 =
                    ps2.executeQuery();

            if (rs2.next()) {

                activeJobs =
                        rs2.getInt(1);
            }

            rs2.close();
            ps2.close();


            // --------------------------------
            // 3. Total Applicants
            // --------------------------------

            String sql3 =
                    "SELECT COUNT(*) "
                    + "FROM APPLICATIONS a "
                    + "JOIN JOBS1 j "
                    + "ON a.JOB_ID = j.JOB_ID "
                    + "WHERE j.RECRUITER_ID = ?";

            PreparedStatement ps3 =
                    con.prepareStatement(sql3);

            ps3.setInt(1, recruiterId);

            ResultSet rs3 =
                    ps3.executeQuery();

            if (rs3.next()) {

                totalApplicants =
                        rs3.getInt(1);
            }

            rs3.close();
            ps3.close();


            // --------------------------------
            // 4. Selected Candidates
            // --------------------------------

            String sql4 =
                    "SELECT COUNT(*) "
                    + "FROM APPLICATIONS a "
                    + "JOIN JOBS1 j "
                    + "ON a.JOB_ID = j.JOB_ID "
                    + "WHERE j.RECRUITER_ID = ? "
                    + "AND a.STATUS = 'Selected'";

            PreparedStatement ps4 =
                    con.prepareStatement(sql4);

            ps4.setInt(1, recruiterId);

            ResultSet rs4 =
                    ps4.executeQuery();

            if (rs4.next()) {

                selectedCandidates =
                        rs4.getInt(1);
            }

            rs4.close();
            ps4.close();

            con.close();


            // --------------------------------
            // HTML
            // --------------------------------

            out.println("<!DOCTYPE html>");

            out.println("<html lang='en'>");

            out.println("<head>");

            out.println("<meta charset='UTF-8'>");

            out.println("<meta name='viewport' "
                    + "content='width=device-width, initial-scale=1.0'>");

            out.println("<title>JobConnect - Recruiter Dashboard</title>");


            // --------------------------------
            // CSS
            // --------------------------------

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

            out.println(".welcome {");
            out.println("margin-bottom: 30px;");
            out.println("}");

            out.println(".welcome h1 {");
            out.println("color: #1e3a8a;");
            out.println("margin-bottom: 8px;");
            out.println("}");

            out.println(".cards {");
            out.println("display: grid;");
            out.println("grid-template-columns: repeat(4, 1fr);");
            out.println("gap: 20px;");
            out.println("}");

            out.println(".card {");
            out.println("background: white;");
            out.println("padding: 25px;");
            out.println("border-radius: 10px;");
            out.println("box-shadow: 0 3px 12px rgba(0,0,0,0.08);");
            out.println("}");

            out.println(".card h3 {");
            out.println("color: #666;");
            out.println("margin-bottom: 15px;");
            out.println("}");

            out.println(".number {");
            out.println("font-size: 32px;");
            out.println("font-weight: bold;");
            out.println("color: #2563eb;");
            out.println("}");

            out.println(".section {");
            out.println("background: white;");
            out.println("padding: 30px;");
            out.println("margin-top: 30px;");
            out.println("border-radius: 10px;");
            out.println("box-shadow: 0 3px 12px rgba(0,0,0,0.08);");
            out.println("}");

            out.println(".section h2 {");
            out.println("margin-bottom: 20px;");
            out.println("}");

            out.println(".actions {");
            out.println("display: flex;");
            out.println("gap: 15px;");
            out.println("}");

            out.println(".action-btn {");
            out.println("padding: 12px 20px;");
            out.println("background: #2563eb;");
            out.println("color: white;");
            out.println("text-decoration: none;");
            out.println("border-radius: 5px;");
            out.println("}");

            out.println(".action-btn:hover {");
            out.println("background: #1d4ed8;");
            out.println("}");

            out.println("@media(max-width: 800px) {");

            out.println(".cards {");
            out.println("grid-template-columns: repeat(2, 1fr);");
            out.println("}");

            out.println(".actions {");
            out.println("flex-direction: column;");
            out.println("}");

            out.println("}");

            out.println("</style>");

            out.println("</head>");

            out.println("<body>");


            // --------------------------------
            // HEADER
            // --------------------------------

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

            out.println("<a href=\'LogoutServlet\'>");
            out.println("Logout");
            out.println("</a>");

            out.println("</nav>");

            out.println("</header>");


            // --------------------------------
            // MAIN
            // --------------------------------

            out.println("<div class='container'>");


            // Welcome

            out.println("<div class='welcome'>");

            out.println("<h1>");
            out.println("Welcome, " + firstName + "!");
            out.println("</h1>");

            out.println("<p>");
            out.println("Manage your jobs and applicants.");
            out.println("</p>");

            out.println("</div>");


            // --------------------------------
            // CARDS
            // --------------------------------

            out.println("<div class='cards'>");


            // Total Jobs

            out.println("<div class='card'>");

            out.println("<h3>");
            out.println("Total Jobs");
            out.println("</h3>");

            out.println("<div class='number'>");
            out.println(totalJobs);
            out.println("</div>");

            out.println("</div>");


            // Active Jobs

            out.println("<div class='card'>");

            out.println("<h3>");
            out.println("Active Jobs");
            out.println("</h3>");

            out.println("<div class='number'>");
            out.println(activeJobs);
            out.println("</div>");

            out.println("</div>");


            // Total Applicants

            out.println("<div class='card'>");

            out.println("<h3>");
            out.println("Total Applicants");
            out.println("</h3>");

            out.println("<div class='number'>");
            out.println(totalApplicants);
            out.println("</div>");

            out.println("</div>");


            // Selected Candidates

            out.println("<div class='card'>");

            out.println("<h3>");
            out.println("Selected Candidates");
            out.println("</h3>");

            out.println("<div class='number'>");
            out.println(selectedCandidates);
            out.println("</div>");

            out.println("</div>");


            out.println("</div>");


            // --------------------------------
            // QUICK ACTIONS
            // --------------------------------

            out.println("<div class='section'>");

            out.println("<h2>");
            out.println("Quick Actions");
            out.println("</h2>");

            out.println("<div class='actions'>");

            out.println("<a href='post-job.html'"
                    + "class='action-btn'>");
            out.println("Post New Job");
            out.println("</a>");

            out.println("<a href='ManageJobsServlet' "
                    + "class='action-btn'>");
            out.println("Manage Jobs");
            out.println("</a>");

            out.println("<a href='ApplicantsServlet' "
                    + "class='action-btn'>");
            out.println("View Applicants");
            out.println("</a>");

            out.println("</div>");

            out.println("</div>");


            out.println("</div>");

            out.println("</body>");

            out.println("</html>");

        } catch (Exception e) {

            e.printStackTrace();

            out.println("<h2>Error loading recruiter dashboard!</h2>");

            out.println("<p>");
            out.println(e.getMessage());
            out.println("</p>");
        }
    }
}