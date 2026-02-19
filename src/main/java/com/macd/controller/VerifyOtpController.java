package com.macd.controller;

import java.io.IOException;

import com.macd.dao.EmployeeDao;
import com.macd.dao.impl.EmployeeDaoImpl;
import com.macd.entity.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/verifyOtp")
public class VerifyOtpController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		String userOtp = req.getParameter("userOtp");

		HttpSession session = req.getSession(false);
		String generatedOtp = (String) session.getAttribute("generatedOtp");
		Employee emp = (Employee) session.getAttribute("empToSave");

		if (generatedOtp != null && generatedOtp.equals(userOtp)) {

			EmployeeDao dao = new EmployeeDaoImpl();
			int insertedId = dao.addEmployee(emp);

			session.removeAttribute("generatedOtp");
			session.removeAttribute("empToSave");

			if (insertedId > 0) {
				req.setAttribute("successMsg", "Registration successful! ID: " + insertedId);
				req.getRequestDispatcher("pages/login.jsp").forward(req, res);
			} else {
				req.setAttribute("errMsg", "Unable to register!");
				req.getRequestDispatcher("pages/register.jsp").forward(req, res);
			}

		} else {
			req.setAttribute("errMsg", "Invalid OTP. Try again.");
			req.getRequestDispatcher("components/otp.jsp").forward(req, res);
		}
	}
}
