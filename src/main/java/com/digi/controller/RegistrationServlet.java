package com.digi.controller;

import com.digi.controller.model.User;
import com.digi.enams.Status;
import com.digi.exceptions.BadRequestException;
import com.digi.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class RegistrationServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String surname = request.getParameter("surname");
        String year = request.getParameter("year");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        UserService service = new UserService();
        String errorMessage = null;
        try {
            service.save(new User(0, name, surname, Integer.parseInt(year), email, password, null, null, Status.INACTIVE));
        } catch (BadRequestException ex) {
            errorMessage = ex.getMessage();
        } catch (Exception ex) {
            errorMessage = "Problem with registering user";
        }
        if (errorMessage != null) {
            request.setAttribute("errorMessage", errorMessage);
            request.getRequestDispatcher("registration-page.jsp").forward(request, response);
        }else {
            response.sendRedirect("home.html");
        }
    }
}
