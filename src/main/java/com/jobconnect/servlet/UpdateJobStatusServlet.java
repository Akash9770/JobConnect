package com.jobconnect.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.jobconnect.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/UpdateJobStatusServlet")
public class UpdateJobStatusServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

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
            response.setContentType("text/html");
            response.getWriter().println("<h2>Access Denied!</h2>");
            return;
        }

        String jobIdString =
                request.getParameter("jobId");

        String status =
                request.getParameter("status");

        try {

            int jobId =
                    Integer.parseInt(jobIdString);

            // Allow only valid statuses
            if (!"Active".equals(status)
                    && !"Closed".equals(status)) {

                response.setContentType("text/html");
                response.getWriter().println("<h2>Invalid Status!</h2>");
                return;
            }

            String sql =
                    "UPDATE JOBS1 "
                    + "SET STATUS = ? "
                    + "WHERE JOB_ID = ?";

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, jobId);

            int result =
                    ps.executeUpdate();

            ps.close();
            con.close();

            if (result > 0) {

                response.sendRedirect(
                        "AdminJobsServlet"
                );

            } else {

                response.setContentType("text/html");

                response.getWriter().println(
                        "<h2>Job status update failed!</h2>"
                );

                response.getWriter().println(
                        "<a href='AdminJobsServlet'>Back to Jobs</a>"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.setContentType("text/html");

            response.getWriter().println(
                    "<h2>Error updating job status!</h2>"
            );

            response.getWriter().println(
                    "<p>" + e.getMessage() + "</p>"
            );

            response.getWriter().println(
                    "<a href='AdminJobsServlet'>Back to Jobs</a>"
            );
        }
    }
}