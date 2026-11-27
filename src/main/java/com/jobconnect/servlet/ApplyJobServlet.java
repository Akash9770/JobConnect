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

@WebServlet("/ApplyJobServlet")
public class ApplyJobServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null || session.getAttribute("userId") == null) {

            out.println("<h2>Please login first.</h2>");
            out.println("<a href='login.html'>Login</a>");

            return;
        }

        try {

            int userId =
                    (Integer) session.getAttribute("userId");

            int jobId =
                    Integer.parseInt(request.getParameter("jobId"));

            Connection con =
                    DBConnection.getConnection();

            // Check whether already applied
            String checkSql =
                    "SELECT APPLICATION_ID "
                    + "FROM APPLICATIONS "
                    + "WHERE USER_ID = ? "
                    + "AND JOB_ID = ?";

            PreparedStatement checkPs =
                    con.prepareStatement(checkSql);

            checkPs.setInt(1, userId);
            checkPs.setInt(2, jobId);

            ResultSet checkRs =
                    checkPs.executeQuery();

            if (checkRs.next()) {

                // Already applied
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<title>Already Applied</title>");

                out.println("<style>");

                out.println("body {");
                out.println("font-family: Arial;");
                out.println("background: #f5f7fb;");
                out.println("text-align: center;");
                out.println("padding-top: 100px;");
                out.println("}");

                out.println(".box {");
                out.println("background: white;");
                out.println("width: 450px;");
                out.println("margin: auto;");
                out.println("padding: 40px;");
                out.println("border-radius: 10px;");
                out.println("box-shadow: 0 3px 12px rgba(0,0,0,0.08);");
                out.println("}");

                out.println("h2 {");
                out.println("color: #dc2626;");
                out.println("}");

                out.println("a {");
                out.println("display: inline-block;");
                out.println("margin-top: 20px;");
                out.println("padding: 12px 20px;");
                out.println("background: #2563eb;");
                out.println("color: white;");
                out.println("text-decoration: none;");
                out.println("border-radius: 5px;");
                out.println("}");

                out.println("</style>");

                out.println("</head>");

                out.println("<body>");

                out.println("<div class='box'>");

                out.println("<h2>");
                out.println("You have already applied for this job.");
                out.println("</h2>");

                out.println("<p>");
                out.println("You cannot apply for the same job twice.");
                out.println("</p>");

                out.println("<a href='JobServlet'>");
                out.println("Back to Jobs");
                out.println("</a>");

                out.println("</div>");

                out.println("</body>");

                out.println("</html>");

                checkRs.close();
                checkPs.close();
                con.close();

                return;
            }

            checkRs.close();
            checkPs.close();

            // Insert new application
            String insertSql =
                    "INSERT INTO APPLICATIONS "
                    + "(USER_ID, JOB_ID, STATUS) "
                    + "VALUES (?, ?, 'Applied')";

            PreparedStatement ps =
                    con.prepareStatement(insertSql);

            ps.setInt(1, userId);
            ps.setInt(2, jobId);

            int result =
                    ps.executeUpdate();

            if (result > 0) {

                out.println("<!DOCTYPE html>");
                out.println("<html>");

                out.println("<head>");

                out.println("<title>Application Submitted</title>");

                out.println("<style>");

                out.println("body {");
                out.println("font-family: Arial;");
                out.println("background: #f5f7fb;");
                out.println("text-align: center;");
                out.println("padding-top: 100px;");
                out.println("}");

                out.println(".box {");
                out.println("background: white;");
                out.println("width: 450px;");
                out.println("margin: auto;");
                out.println("padding: 40px;");
                out.println("border-radius: 10px;");
                out.println("box-shadow: 0 3px 12px rgba(0,0,0,0.08);");
                out.println("}");

                out.println("h2 {");
                out.println("color: #16a34a;");
                out.println("}");

                out.println("a {");
                out.println("display: inline-block;");
                out.println("margin-top: 20px;");
                out.println("margin-right: 10px;");
                out.println("padding: 12px 20px;");
                out.println("background: #2563eb;");
                out.println("color: white;");
                out.println("text-decoration: none;");
                out.println("border-radius: 5px;");
                out.println("}");

                out.println("</style>");

                out.println("</head>");

                out.println("<body>");

                out.println("<div class='box'>");

                out.println("<h2>");
                out.println("Application Submitted Successfully!");
                out.println("</h2>");

                out.println("<p>");
                out.println("Your job application has been submitted.");
                out.println("</p>");

                out.println("<a href='JobServlet'>");
                out.println("Back to Jobs");
                out.println("</a>");

                out.println("<a href='ApplicationServlet'>");
                out.println("My Applications");
                out.println("</a>");

                out.println("</div>");

                out.println("</body>");

                out.println("</html>");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

            out.println("<h2>Error while applying for job!</h2>");

            out.println("<p>");
            out.println(e.getMessage());
            out.println("</p>");

            out.println("<a href='JobServlet'>");
            out.println("Back to Jobs");
            out.println("</a>");
        }
    }
}