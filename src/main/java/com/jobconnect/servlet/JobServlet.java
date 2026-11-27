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

@WebServlet("/JobServlet")
public class JobServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        // Check login
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("index.html");
            return;
        }

        // Get search values
        String keyword = request.getParameter("keyword");
        String location = request.getParameter("location");
        String experience = request.getParameter("experience");

        if (keyword == null) {
            keyword = "";
        }

        if (location == null) {
            location = "";
        }

        if (experience == null) {
            experience = "";
        }

        keyword = keyword.trim();
        location = location.trim();
        experience = experience.trim();

        // SQL
        StringBuilder sql = new StringBuilder();

        sql.append("SELECT JOB_ID, JOB_TITLE, COMPANY_NAME, ");
        sql.append("LOCATION, SALARY, EXPERIENCE, SKILLS, DESCRIPTION ");
        sql.append("FROM JOBS1 ");
        sql.append("WHERE STATUS = 'Active' ");

        // Keyword search
        if (!keyword.isEmpty()) {
            sql.append("AND (");
            sql.append("UPPER(JOB_TITLE) LIKE UPPER(?) ");
            sql.append("OR UPPER(COMPANY_NAME) LIKE UPPER(?) ");
            sql.append("OR UPPER(SKILLS) LIKE UPPER(?)");
            sql.append(") ");
        }

        // Location search
        if (!location.isEmpty()) {
            sql.append("AND UPPER(LOCATION) LIKE UPPER(?) ");
        }

        // Experience search
        if (!experience.isEmpty()) {
            sql.append("AND UPPER(EXPERIENCE) LIKE UPPER(?) ");
        }

        sql.append("ORDER BY POSTED_DATE DESC");

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql.toString());

            int parameterIndex = 1;

            // Keyword
            if (!keyword.isEmpty()) {

                ps.setString(parameterIndex++, "%" + keyword + "%");
                ps.setString(parameterIndex++, "%" + keyword + "%");
                ps.setString(parameterIndex++, "%" + keyword + "%");
            }

            // Location
            if (!location.isEmpty()) {

                ps.setString(
                        parameterIndex++,
                        "%" + location + "%"
                );
            }

            // Experience
            if (!experience.isEmpty()) {

                ps.setString(
                        parameterIndex++,
                        "%" + experience + "%"
                );
            }

            ResultSet rs = ps.executeQuery();

            // ================= HTML START =================

            out.println("<!DOCTYPE html>");

            out.println("<html lang='en'>");

            out.println("<head>");

            out.println("<meta charset='UTF-8'>");

            out.println("<meta name='viewport' "
                    + "content='width=device-width, initial-scale=1.0'>");

            out.println("<title>JobConnect - Find Jobs</title>");

            // ================= CSS =================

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

            out.println(".title {");
            out.println("color: #1e3a8a;");
            out.println("margin-bottom: 10px;");
            out.println("}");

            out.println(".subtitle {");
            out.println("color: #666;");
            out.println("margin-bottom: 25px;");
            out.println("}");

            // Search box

            out.println(".search-box {");
            out.println("background: white;");
            out.println("padding: 20px;");
            out.println("border-radius: 10px;");
            out.println("box-shadow: 0 3px 12px rgba(0,0,0,0.08);");
            out.println("margin-bottom: 30px;");
            out.println("}");

            out.println(".search-form {");
            out.println("display: grid;");
            out.println("grid-template-columns: 2fr 1.5fr 1.2fr auto;");
            out.println("gap: 12px;");
            out.println("}");

            out.println(".search-form input,");
            out.println(".search-form select {");
            out.println("padding: 13px;");
            out.println("border: 1px solid #d1d5db;");
            out.println("border-radius: 6px;");
            out.println("font-size: 14px;");
            out.println("}");

            out.println(".search-btn {");
            out.println("padding: 13px 22px;");
            out.println("background: #2563eb;");
            out.println("color: white;");
            out.println("border: none;");
            out.println("border-radius: 6px;");
            out.println("cursor: pointer;");
            out.println("font-weight: bold;");
            out.println("}");

            out.println(".search-btn:hover {");
            out.println("background: #1d4ed8;");
            out.println("}");

            // Jobs

            out.println(".jobs {");
            out.println("display: grid;");
            out.println("grid-template-columns: repeat(2, 1fr);");
            out.println("gap: 20px;");
            out.println("}");

            out.println(".job-card {");
            out.println("background: white;");
            out.println("padding: 25px;");
            out.println("border-radius: 10px;");
            out.println("box-shadow: 0 3px 12px rgba(0,0,0,0.08);");
            out.println("}");

            out.println(".job-card h2 {");
            out.println("color: #1e3a8a;");
            out.println("margin-bottom: 15px;");
            out.println("}");

            out.println(".job-card p {");
            out.println("margin-bottom: 10px;");
            out.println("color: #555;");
            out.println("}");

            out.println(".skills {");
            out.println("color: #2563eb;");
            out.println("font-weight: bold;");
            out.println("}");

            out.println(".apply-btn {");
            out.println("display: inline-block;");
            out.println("margin-top: 15px;");
            out.println("padding: 12px 22px;");
            out.println("background: #2563eb;");
            out.println("color: white;");
            out.println("border: none;");
            out.println("border-radius: 5px;");
            out.println("cursor: pointer;");
            out.println("font-size: 15px;");
            out.println("}");

            out.println(".apply-btn:hover {");
            out.println("background: #1d4ed8;");
            out.println("}");

            out.println(".no-jobs {");
            out.println("background: white;");
            out.println("padding: 30px;");
            out.println("border-radius: 10px;");
            out.println("text-align: center;");
            out.println("color: #666;");
            out.println("}");

            out.println("@media(max-width: 800px) {");

            out.println(".jobs {");
            out.println("grid-template-columns: 1fr;");
            out.println("}");

            out.println(".search-form {");
            out.println("grid-template-columns: 1fr;");
            out.println("}");

            out.println("nav a {");
            out.println("margin-left: 8px;");
            out.println("}");

            out.println("}");

            out.println("</style>");

            out.println("</head>");

            out.println("<body>");

            // ================= HEADER =================

            out.println("<header>");

            out.println("<div class='logo'>JobConnect</div>");

            out.println("<nav>");

            out.println("<a href='JobSeekerDashboardServlet'>Dashboard</a>");

            out.println("<a href='JobServlet'>Jobs</a>");

            out.println("<a href='ApplicationServlet'>Applications</a>");

            out.println("<a href='LogoutServlet'>Logout</a>");

            out.println("</nav>");

            out.println("</header>");

            // ================= MAIN =================

            out.println("<div class='container'>");

            out.println("<h1 class='title'>Find Jobs</h1>");

            out.println("<p class='subtitle'>");
            out.println("Search for your perfect job opportunity.");
            out.println("</p>");

            // ================= SEARCH FORM =================

            out.println("<div class='search-box'>");

            out.println("<form class='search-form' "
                    + "action='JobServlet' method='get'>");

            out.println("<input type='text' "
                    + "name='keyword' "
                    + "placeholder='Job title or keyword' "
                    + "value='" + keyword + "'>");

            out.println("<input type='text' "
                    + "name='location' "
                    + "placeholder='Location' "
                    + "value='" + location + "'>");

            out.println("<select name='experience'>");

            out.println("<option value=''>Experience</option>");

            out.println("<option value='Fresher' "
                    + (experience.equals("Fresher")
                    ? "selected" : "") + ">Fresher</option>");

            out.println("<option value='0-2 Years' "
                    + (experience.equals("0-2 Years")
                    ? "selected" : "") + ">0-2 Years</option>");

            out.println("<option value='2-5 Years' "
                    + (experience.equals("2-5 Years")
                    ? "selected" : "") + ">2-5 Years</option>");

            out.println("</select>");

            out.println("<button type='submit' class='search-btn'>");
            out.println("Search");
            out.println("</button>");

            out.println("</form>");

            out.println("</div>");

            // ================= JOB CARDS =================

            out.println("<div class='jobs'>");

            boolean jobsFound = false;

            while (rs.next()) {

                jobsFound = true;

                int jobId = rs.getInt("JOB_ID");

                out.println("<div class='job-card'>");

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

                out.println("<p class='skills'>");
                out.println("<b>Skills:</b> ");
                out.println(rs.getString("SKILLS"));
                out.println("</p>");

                out.println("<p>");
                out.println("<b>Description:</b> ");
                out.println(rs.getString("DESCRIPTION"));
                out.println("</p>");

                // Apply

                out.println("<form action='ApplyJobServlet' "
                        + "method='post'>");

                out.println("<input type='hidden' "
                        + "name='jobId' "
                        + "value='" + jobId + "'>");

                out.println("<button type='submit' "
                        + "class='apply-btn'>");

                out.println("Apply Now");

                out.println("</button>");

                out.println("</form>");

                out.println("</div>");
            }

            out.println("</div>");

            // ================= NO JOBS =================

            if (!jobsFound) {

                out.println("<div class='no-jobs'>");

                out.println("<h2>No matching jobs found</h2>");

                out.println("<p>");
                out.println("Try another keyword, location or experience.");
                out.println("</p>");

                out.println("</div>");
            }

            out.println("</div>");

            out.println("</body>");

            out.println("</html>");

            // Close resources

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