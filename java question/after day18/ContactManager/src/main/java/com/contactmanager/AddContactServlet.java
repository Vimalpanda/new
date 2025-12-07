package com.contactmanager;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class AddContactServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");

        Contact c = new Contact(name, email, phone);
        ContactStore.add(c);

        resp.sendRedirect("viewContacts");
    }
}
