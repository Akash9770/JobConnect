package com.jobconnect.servlet;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = {
    "/JobSeekerDashboardServlet",
    "/RecruiterDashboardServlet",
    "/AdminDashboardServlet",
    "/JobServlet",
    "/ApplicationServlet",
    "/ApplyJobServlet",
    "/PostJobServlet",
    "/ManageJobsServlet",
    "/ApplicantsServlet",
    "/UpdateApplicationServlet",
    "/ManageUsersServlet",
    "/UpdateUserStatusServlet",
    "/AdminJobsServlet",
    "/UpdateJobStatusServlet",
    "/ManageApplicationsServlet",
    "/UpdateApplicationStatusAdminServlet"
})
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest =
                (HttpServletRequest) request;

        HttpServletResponse httpResponse =
                (HttpServletResponse) response;

        // ==========================================
        // 1. PREVENT BROWSER CACHING
        // ==========================================

        httpResponse.setHeader(
                "Cache-Control",
                "no-cache, no-store, must-revalidate"
        );

        httpResponse.setHeader(
                "Pragma",
                "no-cache"
        );

        httpResponse.setDateHeader(
                "Expires",
                0
        );

        // ==========================================
        // 2. CHECK EXISTING SESSION
        // ==========================================

        HttpSession session =
                httpRequest.getSession(false);

        // ==========================================
        // 3. CHECK WHETHER USER IS LOGGED IN
        // ==========================================

        if (session == null ||
            session.getAttribute("userId") == null) {

            httpResponse.sendRedirect(
                    httpRequest.getContextPath()
                    + "/index.html"
            );

            return;
        }

        // ==========================================
        // 4. USER IS LOGGED IN
        // ==========================================

        chain.doFilter(request, response);
    }
}