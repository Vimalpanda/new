package com.contactmanager;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class UpdateContactServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int index = Integer.parseInt(req.getParameter("index"));
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");

        Contact updated = new Contact(name, email, phone);
        ContactStore.update(index, updated);

        
        resp.sendRedirect("viewContacts");
    }
}
