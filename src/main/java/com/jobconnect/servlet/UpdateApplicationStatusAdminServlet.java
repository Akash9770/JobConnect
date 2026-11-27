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

@WebServlet("/UpdateApplicationStatusAdminServlet")
public class UpdateApplicationStatusAdminServlet extends HttpServlet {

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

            response.getWriter().println(
                    "<h2>Access Denied!</h2>"
            );

            return;
        }

        String applicationIdString =
                request.getParameter("applicationId");

        String status =
                request.getParameter("status");

        try {

            int applicationId =
                    Integer.parseInt(applicationIdString);

            // Check valid application status
            if (!"Applied".equals(status)
                    && !"Under Review".equals(status)
                    && !"Shortlisted".equals(status)
                    && !"Selected".equals(status)
                    && !"Rejected".equals(status)) {

                response.setContentType("text/html");

                response.getWriter().println(
                        "<h2>Invalid Status!</h2>"
                );

                return;
            }

            String sql =
                    "UPDATE APPLICATIONS "
                    + "SET STATUS = ? "
                    + "WHERE APPLICATION_ID = ?";

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, applicationId);

            int result =
                    ps.executeUpdate();

            ps.close();
            con.close();

            if (result > 0) {

                response.sendRedirect(
                        "ManageApplicationsServlet"
                );

            } else {

                response.setContentType("text/html");

                response.getWriter().println(
                        "<h2>Application status update failed!</h2>"
                );

                response.getWriter().println(
                        "<a href='ManageApplicationsServlet'>"
                        + "Back to Applications"
                        + "</a>"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.setContentType("text/html");

            response.getWriter().println(
                    "<h2>Error updating application status!</h2>"
            );

            response.getWriter().println(
                    "<p>" + e.getMessage() + "</p>"
            );

            response.getWriter().println(
                    "<a href='ManageApplicationsServlet'>"
                    + "Back to Applications"
                    + "</a>"
            );
        }
    }
}