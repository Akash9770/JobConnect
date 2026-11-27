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

@WebServlet("/ManageJobsServlet")
public class ManageJobsServlet extends HttpServlet {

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
                "SELECT JOB_ID, JOB_TITLE, COMPANY_NAME, "
                + "LOCATION, SALARY, EXPERIENCE, SKILLS, "
                + "STATUS, POSTED_DATE "
                + "FROM JOBS1 "
                + "WHERE RECRUITER_ID = ? "
                + "ORDER BY POSTED_DATE DESC";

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

            out.println("<title>JobConnect - Manage Jobs</title>");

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
            out.println("width: 90%;");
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

            out.println(".job-card {");
            out.println("background: white;");
            out.println("padding: 25px;");
            out.println("margin-bottom: 20px;");
            out.println("border-radius: 10px;");
            out.println("box-shadow: 0 3px 12px rgba(0,0,0,0.08);");
            out.println("}");

            out.println(".job-card h2 {");
            out.println("color: #1e3a8a;");
            out.println("margin-bottom: 15px;");
            out.println("}");

            out.println(".job-card p {");
            out.println("margin-bottom: 8px;");
            out.println("color: #555;");
            out.println("}");

            out.println(".status {");
            out.println("font-weight: bold;");
            out.println("color: #16a34a;");
            out.println("}");

            out.println(".btn {");
            out.println("display: inline-block;");
            out.println("margin-top: 15px;");
            out.println("padding: 10px 18px;");
            out.println("background: #2563eb;");
            out.println("color: white;");
            out.println("text-decoration: none;");
            out.println("border-radius: 5px;");
            out.println("}");

            out.println(".btn:hover {");
            out.println("background: #1d4ed8;");
            out.println("}");

            out.println(".empty {");
            out.println("background: white;");
            out.println("padding: 30px;");
            out.println("border-radius: 10px;");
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

            out.println("<a href='LogoutServlet'>");
            out.println("Logout");
            out.println("</a>");

            out.println("</nav>");

            out.println("</header>");

            // MAIN

            out.println("<div class='container'>");

            out.println("<h1>Manage My Jobs</h1>");

            out.println("<p class='subtitle'>");
            out.println("View all jobs posted by you.");
            out.println("</p>");

            boolean jobsFound = false;

            while (rs.next()) {

                jobsFound = true;

               

                out.println("<h2>");
                out.println(rs.getString("JOB_TITLE"));
                out.println("</h2>");

                out.println("<p>");
                out.println("<b>Company:</b> ");
                out.println(rs.getString("COMPANY_NAME"));
                out.println("</p>");

                out.println("<p>");
                out.println("<b>Location:</b> ");
                out.println(rs.getString("LOCATION"));
                out.println("</p>");

                out.println("<p>");
                out.println("<b>Salary:</b> ");
                out.println(rs.getString("SALARY"));
                out.println("</p>");

                out.println("<p>");
                out.println("<b>Experience:</b> ");
                out.println(rs.getString("EXPERIENCE"));
                out.println("</p>");

                out.println("<p>");
                out.println("<b>Skills:</b> ");
                out.println(rs.getString("SKILLS"));
                out.println("</p>");

                out.println("<p>");
                out.println("<b>Status:</b> ");

                out.println("<span class='status'>");
                out.println(rs.getString("STATUS"));
                out.println("</span>");

                out.println("</p>");

                out.println("<p>");
                out.println("<b>Posted Date:</b> ");
                out.println(rs.getDate("POSTED_DATE"));
                out.println("</p>");

                // View applicants
                out.println("<a class='btn' "
                        + "href='ApplicantsServlet'>");

                out.println("View Applicants");

                out.println("</a>");

                out.println("</div>");
            }

            if (!jobsFound) {

                out.println("<div class='empty'>");

                out.println("<h2>No Jobs Found</h2>");

                out.println("<p>");
                out.println("You have not posted any jobs yet.");
                out.println("</p>");

                out.println("<a class='btn' "
                        + "href='post-job.html'>");

                out.println("Post Your First Job");

                out.println("</a>");

                out.println("</div>");
            }

            out.println("</div>");

            out.println("</body>");

            out.println("</html>");

            rs.close();

            ps.close();

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

            out.println("<h2>Error loading jobs!</h2>");

            out.println("<p>");
            out.println(e.getMessage());
            out.println("</p>");
        }
    }
}