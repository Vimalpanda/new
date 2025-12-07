package com.contactmanager;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class EditContactServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int index = Integer.parseInt(req.getParameter("index"));
        Contact c = ContactStore.getByIndex(index);

        req.setAttribute("contact", c);
        req.setAttribute("index", index);

        RequestDispatcher rd = req.getRequestDispatcher("editContact.jsp");
        rd.forward(req, resp);
    }
}
