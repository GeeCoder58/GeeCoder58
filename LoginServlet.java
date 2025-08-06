package controller;

import dao.UserDAO;
import model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            UserDAO userDAO = new UserDAO();
            User user = userDAO.login(email, password);

            if (user != null) {
                // Login successful, create session
                HttpSession session = request.getSession();
                session.setAttribute("user", user);

                // Redirect based on user role
                String role = user.getUserRole();

                switch (role) {
                    case "Student":
                        response.sendRedirect("studentDashboard.jsp");
                        break;
                    case "Teacher":
                        response.sendRedirect("teacherDashboard.jsp");
                        break;
                    case "Admin":
                        response.sendRedirect("adminDashboard.jsp");
                        break;
                    case "Parent":
                        response.sendRedirect("parentDashboard.jsp");
                        break;
                    default:
                        // Fallback page if role is unknown
                        response.sendRedirect("index.jsp");
                        break;
                }

            } else {
                // Login failed
                request.setAttribute("error", "Invalid email/password or account not active.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException("Database error while logging in.");
        }
    }

    // Optional: GET request just redirects to login page
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("login.jsp");
    }
}
