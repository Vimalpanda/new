package com.contactmanager;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class DeleteContactServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int index = Integer.parseInt(req.getParameter("index"));
        ContactStore.delete(index);

        req.setAttribute("message", "Contact deleted successfully!");

        RequestDispatcher rd = req.getRequestDispatcher("viewContacts");
        rd.forward(req, resp);
    }
}
