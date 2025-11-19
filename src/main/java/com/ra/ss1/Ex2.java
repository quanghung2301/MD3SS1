package com.ra.session1;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "exercise02" , value = "/exercise02")
public class Exercise02Servlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("id" , 1);
        req.setAttribute("name" , "Huấn");
        req.setAttribute("email","huanrose@gmail.com");
        req.setAttribute("age", 18);
        req.getRequestDispatcher("exercise02.jsp").forward(req, resp);
    }
}