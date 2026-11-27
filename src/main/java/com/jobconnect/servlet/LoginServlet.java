package com.jobconnect.servlet;

import java.io.IOException;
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

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String sql =
                "SELECT user_id, first_name, last_name, "
                + "account_type, status "
                + "FROM USERS "
                + "WHERE email = ? AND password = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String status = rs.getString("status");

                if ("Active".equals(status)) {

                    // Create session
                    HttpSession session =
                            request.getSession();

                    session.setAttribute(
                            "userId",
                            rs.getInt("user_id")
                    );

                    session.setAttribute(
                            "firstName",
                            rs.getString("first_name")
                    );

                    session.setAttribute(
                            "lastName",
                            rs.getString("last_name")
                    );

                    session.setAttribute(
                            "accountType",
                            rs.getString("account_type")
                    );

                    String accountType =
                            rs.getString("account_type");

                    String dashboardPage;

                    // Job Seeker
                    if ("Job Seeker".equals(accountType)) {

                        dashboardPage =
                                "JobSeekerDashboardServlet";

                    }

                    // Recruiter
                else if ("Recruiter".equals(accountType)) {
                    dashboardPage = "RecruiterDashboardServlet";
                }

                    // Admin
                    else if ("Admin".equals(accountType)) {
                    dashboardPage = "AdminDashboardServlet";
                }
                    // Default
                    else {

                        dashboardPage =
                                "dashboard.html";
                    }

                    rs.close();
                    ps.close();
                    con.close();

                    // Redirect to dashboard
                    response.sendRedirect(dashboardPage);

                } else {

                    rs.close();
                    ps.close();
                    con.close();

                    response.setContentType("text/html");

                    response.getWriter().println(
                            "<h2>Your account is inactive.</h2>"
                    );

                    response.getWriter().println(
                            "<a href='login.html'>Back to Login</a>"
                    );
                }

            } else {

                rs.close();
                ps.close();
                con.close();

                response.setContentType("text/html");

                response.getWriter().println(
                        "<h2>Invalid Email or Password!</h2>"
                );

                response.getWriter().println(
                        "<a href='login.html'>Try Again</a>"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.setContentType("text/html");

            response.getWriter().println(
                    "<h2>Login Error!</h2>"
            );

            response.getWriter().println(
                    "<p>" + e.getMessage() + "</p>"
            );
        }
    }
}