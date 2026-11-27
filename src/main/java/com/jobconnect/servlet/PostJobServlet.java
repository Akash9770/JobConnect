package com.jobconnect.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.jobconnect.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/PostJobServlet")
public class PostJobServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try {

            // Get recruiter session
            HttpSession session = request.getSession(false);

            if (session == null ||
                session.getAttribute("userId") == null) {

                out.println("<h2>Please login first.</h2>");
                out.println("<a href='login.html'>Login</a>");
                return;
            }

            int recruiterId =
                    (Integer) session.getAttribute("userId");

            String accountType =
                    (String) session.getAttribute("accountType");

            // Only recruiter can post jobs
            if (!"Recruiter".equals(accountType)) {

                out.println("<h2>Access Denied!</h2>");
                out.println("<p>Only recruiters can post jobs.</p>");
                return;
            }

            // Get form data
            String jobTitle =
                    request.getParameter("jobTitle");

            String companyName =
                    request.getParameter("companyName");

            String location =
                    request.getParameter("location");

            String salary =
                    request.getParameter("salary");

            String experience =
                    request.getParameter("experience");

            String skills =
                    request.getParameter("skills");

            String description =
                    request.getParameter("description");

            // SQL query
            String sql =
                    "INSERT INTO JOBS1 "
                    + "(JOB_TITLE, COMPANY_NAME, LOCATION, "
                    + "SALARY, EXPERIENCE, SKILLS, DESCRIPTION, "
                    + "RECRUITER_ID, STATUS) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, 'Active')";

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, jobTitle);
            ps.setString(2, companyName);
            ps.setString(3, location);
            ps.setString(4, salary);
            ps.setString(5, experience);
            ps.setString(6, skills);
            ps.setString(7, description);
            ps.setInt(8, recruiterId);

            int result =
                    ps.executeUpdate();

            if (result > 0) {

                out.println("<html>");
                out.println("<body>");

                out.println("<h2>Job Posted Successfully!</h2>");

                out.println("<p>Your job has been added successfully.</p>");

                out.println("<a href='JobServlet'>View Jobs</a>");

                out.println("</body>");
                out.println("</html>");

            } else {

                out.println("<h2>Job Posting Failed!</h2>");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

            out.println("<h2>Error while posting job!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}