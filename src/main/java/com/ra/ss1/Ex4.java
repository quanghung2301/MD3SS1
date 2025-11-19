package com.ra.session1;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "exercise04" , value = "/exercise04")
public class Exercise04Servlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("exercise04.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Lấy dữ liệu từ form
        String usdString = request.getParameter("usd");
        String rateString = request.getParameter("rate");

        double usd = Double.parseDouble(usdString);
        double rate = Double.parseDouble(rateString);
        double vnd = usd * rate; // Tính toán VND

        // Đưa dữ liệu vào request để chuyển tiếp đến JSP
        request.setAttribute("usd", usd);
        request.setAttribute("rate", rate);
        request.setAttribute("vnd", vnd);

        // Chuyển tiếp đến JSP để hiển thị kết quả
        request.getRequestDispatcher("result.jsp").forward(request, response);
    }

}