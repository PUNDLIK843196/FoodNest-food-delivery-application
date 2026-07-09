package com.fooddelivery.controller;

import java.io.IOException;
import java.util.List;

import com.fooddelivery.dao.AddressDAO;
import com.fooddelivery.daoimpl.AddressDAOImpl;
import com.fooddelivery.model.Address;
import com.fooddelivery.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/address")
public class AddressServlet extends HttpServlet {

    private AddressDAO addressDAO;

    @Override
    public void init() {

        addressDAO = new AddressDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {

            case "delete":
                deleteAddress(request, response);
                break;

            case "setDefault":
                setDefault(request, response);
                break;

            default:
                listAddresses(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("add".equals(action)) {
            addAddress(request, response);
        } else if ("update".equals(action)) {
            updateAddress(request, response);
        }
    }

 // ================= ADD ADDRESS =================
    private void addAddress(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        Address address = new Address();

        address.setUserId(user.getUserId());

        address.setAddressLine(
                request.getParameter("addressLine"));

        address.setCity(
                request.getParameter("city"));

        address.setState(
                request.getParameter("state"));

        address.setPincode(
                request.getParameter("pincode"));

        // Save as non-default
        address.setDefault(false);

        addressDAO.addAddress(address);

        // Check from where request came
        String source = request.getParameter("source");

        if ("checkout".equals(source)) {

            response.sendRedirect(
                    request.getContextPath() + "/checkout");

        } else {

            response.sendRedirect(
                    request.getContextPath()
                    + "/address?action=list");
        }
    }

    // ================= LIST ADDRESSES =================
    private void listAddresses(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
        	response.sendRedirect(request.getContextPath()+ "/login.jsp");
            return;
        }

        List<Address> list = addressDAO.getAddressesByUserId(user.getUserId());

        request.setAttribute("addressList", list);
        request.getRequestDispatcher("/WEB-INF/views/address.jsp").forward(request, response);
    }

    // ================= DELETE ADDRESS =================
    private void deleteAddress(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int addressId = Integer.parseInt(request.getParameter("id"));

        addressDAO.deleteAddress(addressId);

        response.sendRedirect("address?action=list");
    }

    // ================= SET DEFAULT =================
    private void setDefault(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int addressId = Integer.parseInt(request.getParameter("id"));

        addressDAO.setDefaultAddress(user.getUserId(), addressId);

        response.sendRedirect("address?action=list");
    }

    // ================= UPDATE ADDRESS =================
    private void updateAddress(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Address address = new Address();

        address.setAddressId(Integer.parseInt(request.getParameter("addressId")));
        address.setAddressLine(request.getParameter("addressLine"));
        address.setCity(request.getParameter("city"));
        address.setState(request.getParameter("state"));
        address.setPincode(request.getParameter("pincode"));

        addressDAO.updateAddress(address);

        response.sendRedirect("address?action=list");
    }
}
