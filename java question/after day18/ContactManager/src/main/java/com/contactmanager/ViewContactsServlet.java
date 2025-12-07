package com.contactmanager;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class ViewContactsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setAttribute("contacts", ContactStore.getAll());

        RequestDispatcher rd = req.getRequestDispatcher("viewContacts.jsp");
        rd.forward(req, resp);
    }
}
