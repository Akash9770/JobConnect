package com.jobconnect.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jobconnect.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        // Get data from registration form
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String accountType = request.getParameter("accountType");

        // Check Password and Confirm Password
        if (!password.equals(confirmPassword)) {

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Registration Failed</title>");
            out.println("</head>");
            out.println("<body>");

            out.println("<h2>Registration Failed!</h2>");
            out.println("<p>Password and Confirm Password do not match.</p>");
            out.println("<a href='register.html'>Go Back to Registration</a>");

            out.println("</body>");
            out.println("</html>");

            return;
        }

        // SQL query
        String sql = "INSERT INTO USERS "
                   + "(first_name, last_name, email, phone, password, account_type) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            // Connect to Oracle
            Connection con = DBConnection.getConnection();

            // Prepare SQL
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, password);
            ps.setString(6, accountType);

            // Execute insert
            int result = ps.executeUpdate();

            if (result > 0) {

                out.println("<html>");
                out.println("<head>");
                out.println("<title>Registration Successful</title>");
                out.println("</head>");
                out.println("<body>");

                out.println("<h2>Registration Successful!</h2>");
                out.println("<p>Your account has been created successfully.</p>");
                out.println("<a href='login.html'>Go to Login</a>");

                out.println("</body>");
                out.println("</html>");

            } else {

                out.println("<h2>Registration Failed!</h2>");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

            // Duplicate email error
            if (e.getErrorCode() == 1) {

                out.println("<html>");
                out.println("<head>");
                out.println("<title>Email Already Registered</title>");
                out.println("</head>");
                out.println("<body>");

                out.println("<h2>Registration Failed!</h2>");
                out.println("<p>Email already registered.</p>");
                out.println("<p>Please use another email address.</p>");
                out.println("<a href='register.html'>Go Back to Registration</a>");

                out.println("</body>");
                out.println("</html>");

            } else {

                out.println("<html>");
                out.println("<head>");
                out.println("<title>Registration Error</title>");
                out.println("</head>");
                out.println("<body>");

                out.println("<h2>Registration Error!</h2>");
                out.println("<p>" + e.getMessage() + "</p>");
                out.println("<a href='register.html'>Go Back</a>");

                out.println("</body>");
                out.println("</html>");
            }

        } catch (Exception e) {

            e.printStackTrace();

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Registration Error</title>");
            out.println("</head>");
            out.println("<body>");

            out.println("<h2>Registration Error!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
            out.println("<a href='register.html'>Go Back</a>");

            out.println("</body>");
            out.println("</html>");
        }
    }
}