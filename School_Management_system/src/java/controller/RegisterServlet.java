package controller;

import dao.AddressDAO;
import dao.UserDAO;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import model.Address;


public class RegisterServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        try {
            userDAO = new UserDAO();
        } catch (SQLException e) {
            throw new ServletException("Unable to initialize UserDAO", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Just forward to the registration JSP
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }

  @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    // 1. Read user form fields
    String firstName = request.getParameter("firstName");
    String lastName = request.getParameter("lastName");
    String email = request.getParameter("email");
    String password = request.getParameter("password");
    String gender = request.getParameter("gender");
    String IDNumber = request.getParameter("IDNumber");
    String phone1 = request.getParameter("phone1");
    String phone2 = request.getParameter("phone2");
    String userRole = request.getParameter("userRole");
    String status = "Active";

    // 2. Read address form fields
    String streetName = request.getParameter("streetName");
    String postalCode = request.getParameter("postalCode");
    String district = request.getParameter("district");
    String country = request.getParameter("country");

    try {
        // Insert Address first
        AddressDAO addressDAO = new AddressDAO();
        Address address = new Address();
        address.setStreetName(streetName);
        address.setPostalCode(postalCode);
        address.setDistrict(district);
        address.setCountry(country);

        int addressId = addressDAO.insertAddress(address);

        // Now insert User with the new addressId
        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPassword(password);  // hash in production
        user.setGender(gender);
        user.setIDNumber(IDNumber);
        user.setPhone1(phone1);
        user.setPhone2(phone2);
        user.setAddressId(addressId);
        user.setUserRole(userRole);
        user.setStatus(status);

        UserDAO userDAO = new UserDAO();
        boolean registered = userDAO.registerUser(user);

        if (registered) {
            response.sendRedirect(request.getContextPath() + "/login");
        } else {
            response.sendRedirect(request.getContextPath() + "/register?error=true");
        }

    } catch (Exception e) {
        e.printStackTrace();
        response.sendRedirect(request.getContextPath() + "/register?error=true");
    }
}

}