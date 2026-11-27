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

@WebServlet("/UpdateApplicationServlet")
public class UpdateApplicationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        HttpSession session = request.getSession(false);

        // Login check
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.html");
            return;
        }

        // Recruiter check
        String accountType =
                (String) session.getAttribute("accountType");

        if (!"Recruiter".equals(accountType)) {
            response.getWriter().println("<h2>Access Denied!</h2>");
            return;
        }

        int recruiterId =
                (Integer) session.getAttribute("userId");

        int applicationId =
                Integer.parseInt(request.getParameter("applicationId"));

        String status =
                request.getParameter("status");

        // Allowed statuses
        if (!status.equals("Applied")
                && !status.equals("Under Review")
                && !status.equals("Shortlisted")
                && !status.equals("Selected")
                && !status.equals("Rejected")) {

            response.getWriter().println("<h2>Invalid Status!</h2>");
            return;
        }

        /*
         * Update only if this application belongs
         * to a job posted by the logged-in recruiter.
         */
        String sql =
                "UPDATE APPLICATIONS "
                + "SET STATUS = ? "
                + "WHERE APPLICATION_ID = ? "
                + "AND JOB_ID IN "
                + "(SELECT JOB_ID FROM JOBS1 WHERE RECRUITER_ID = ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, applicationId);
            ps.setInt(3, recruiterId);

            int result = ps.executeUpdate();

            if (result > 0) {

                response.sendRedirect("ApplicantsServlet");

            } else {

                response.getWriter().println(
                        "<h2>Application update failed!</h2>"
                );

                response.getWriter().println(
                        "<p>You can update only applications for your own jobs.</p>"
                );

                response.getWriter().println(
                        "<a href='ApplicantsServlet'>Back to Applicants</a>"
                );
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "<h2>Error updating application!</h2>"
            );

            response.getWriter().println(
                    "<p>" + e.getMessage() + "</p>"
            );
        }
    }
}