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

@WebServlet("/JobSeekerDashboardServlet")
public class JobSeekerDashboardServlet extends HttpServlet {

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

        String sql =
                "SELECT "
                + "COUNT(*) AS total, "
                + "SUM(CASE WHEN status = 'Under Review' THEN 1 ELSE 0 END) AS under_review, "
                + "SUM(CASE WHEN status = 'Shortlisted' THEN 1 ELSE 0 END) AS shortlisted, "
                + "SUM(CASE WHEN status = 'Selected' THEN 1 ELSE 0 END) AS selected "
                + "FROM APPLICATIONS "
                + "WHERE user_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            int total = 0;
            int underReview = 0;
            int shortlisted = 0;
            int selected = 0;

            if (rs.next()) {

                total = rs.getInt("total");

                underReview =
                        rs.getInt("under_review");

                shortlisted =
                        rs.getInt("shortlisted");

                selected =
                        rs.getInt("selected");
            }

            String firstName =
                    (String) session.getAttribute("firstName");

            // HTML START

            out.println("<!DOCTYPE html>");

            out.println("<html lang='en'>");

            out.println("<head>");

            out.println("<meta charset='UTF-8'>");

            out.println("<meta name='viewport' "
                    + "content='width=device-width, initial-scale=1.0'>");

            out.println("<title>JobConnect - Job Seeker Dashboard</title>");

            // CSS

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

            // HEADER

            out.println("<header>");

            out.println("<div class='logo'>");
            out.println("JobConnect");
            out.println("</div>");

            out.println("<nav>");

            out.println("<a href='JobSeekerDashboardServlet'>");
            out.println("Dashboard");
            out.println("</a>");

            // CORRECTED
            out.println("<a href='JobServlet'>");
            out.println("Jobs");
            out.println("</a>");

            out.println("<a href='ApplicationServlet'>");
            out.println("Applications");
            out.println("</a>");

            out.println("<a href='LogoutServlet'>");
            out.println("Logout");
            out.println("</a>");

            out.println("</nav>");

            out.println("</header>");

            // MAIN

            out.println("<div class='container'>");

            // Welcome

            out.println("<div class='welcome'>");

            out.println("<h1>");
            out.println("Welcome, " + firstName + "!");
            out.println("</h1>");

            out.println("<p>");
            out.println("Manage your job search and applications.");
            out.println("</p>");

            out.println("</div>");

            // CARDS

            out.println("<div class='cards'>");

            // Applied Jobs

            out.println("<div class='card'>");

            out.println("<h3>");
            out.println("Applied Jobs");
            out.println("</h3>");

            out.println("<div class='number'>");
            out.println(total);
            out.println("</div>");

            out.println("</div>");

            // Under Review

            out.println("<div class='card'>");

            out.println("<h3>");
            out.println("Under Review");
            out.println("</h3>");

            out.println("<div class='number'>");
            out.println(underReview);
            out.println("</div>");

            out.println("</div>");

            // Shortlisted

            out.println("<div class='card'>");

            out.println("<h3>");
            out.println("Shortlisted");
            out.println("</h3>");

            out.println("<div class='number'>");
            out.println(shortlisted);
            out.println("</div>");

            out.println("</div>");

            // Selected

            out.println("<div class='card'>");

            out.println("<h3>");
            out.println("Selected");
            out.println("</h3>");

            out.println("<div class='number'>");
            out.println(selected);
            out.println("</div>");

            out.println("</div>");

            out.println("</div>");

            // QUICK ACTIONS

            out.println("<div class='section'>");

            out.println("<h2>");
            out.println("Quick Actions");
            out.println("</h2>");

            out.println("<div class='actions'>");

            // CORRECTED
            out.println("<a href='JobServlet' class='action-btn'>");
            out.println("Search Jobs");
            out.println("</a>");

            out.println("<a href='ApplicationServlet' class='action-btn'>");
            out.println("My Applications");
            out.println("</a>");

            out.println("</div>");

            out.println("</div>");

            out.println("</div>");

            out.println("</body>");

            out.println("</html>");

            // CLOSE DATABASE

            rs.close();

            ps.close();

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

            out.println("<h2>Error loading dashboard!</h2>");

            out.println("<p>");
            out.println(e.getMessage());
            out.println("</p>");
        }
    }
}