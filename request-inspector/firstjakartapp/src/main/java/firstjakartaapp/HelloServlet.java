package firstjakartaapp;

import java.io.IOException;
import java.util.Enumeration;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/plain");

        // ---------------------------
        // 🔥 1. SESSION COUNTER
        // ---------------------------
        HttpSession session = req.getSession();   // Get or create session
        Integer counter = (Integer) session.getAttribute("counter");

        if (counter == null) {
            counter = 1;  // first visit
        } else {
            counter++;    // increment
        }

        session.setAttribute("counter", counter);

        resp.getWriter().println("Visit counter for this client: " + counter);
        resp.getWriter().println("Session ID: " + session.getId());
        resp.getWriter().println("-----------------abdellah-----\n");

        // ---------------------------
        // 2. METHOD
        // ---------------------------
        resp.getWriter().println("Method: " + req.getMethod());

        // 3. URL
        resp.getWriter().println("URL: " + req.getRequestURL().toString());

        // 4. Client IP
        resp.getWriter().println("Client IP: " + req.getRemoteAddr());

        // 5. Headers
        resp.getWriter().println("\nHeaders:");
        Enumeration<String> headerNames = req.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String name = headerNames.nextElement();
            String value = req.getHeader(name);
            resp.getWriter().println("  " + name + ": " + value);
        }

        // 6. Parameters
        resp.getWriter().println("\nParameters:");
        for (String param : req.getParameterMap().keySet()) {
            resp.getWriter().println("  " + param + ": " + req.getParameter(param));
        }

        // 7. Cookies
        resp.getWriter().println("\nCookies:");
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                resp.getWriter().println("  " + c.getName() + ": " + c.getValue());
            }
        } else {
            resp.getWriter().println("  none");
        }
    }
}
