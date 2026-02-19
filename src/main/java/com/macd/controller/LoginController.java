package com.macd.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.macd.dao.EmployeeDao;
import com.macd.dao.impl.EmployeeDaoImpl;
import com.macd.entity.Employee;
import com.macd.util.PasswordUtil;

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email").trim();
		String password = request.getParameter("password").trim();

		if (email.isBlank() || password.isBlank()) {
			request.setAttribute("errMsg", "input email & password both!");
			request.getRequestDispatcher("pages/login.jsp").forward(request, response);
		}

		EmployeeDao dao = new EmployeeDaoImpl();
		Employee empByEmail = dao.getEmpByEmail(email);
		if (empByEmail != null) {

//			if (empByEmail.getPassword().equals(password)) {
			if (PasswordUtil.verify(password, empByEmail.getPassword())) {

				HttpSession session=request.getSession();// creating new session
				session.setAttribute("auth_user", empByEmail);
				session.setAttribute("isLoggedIn", true);
				
				session.setMaxInactiveInterval(5*60);
				
				response.sendRedirect("pages/admin/dashboard.jsp");
				
			} else {
				request.setAttribute("errMsg", "invalid credentials!");
				request.getRequestDispatcher("pages/login.jsp").forward(request, response);
			}

		} else {
			request.setAttribute("errMsg", "email doesn't exist!");
			request.getRequestDispatcher("pages/login.jsp").forward(request, response);
		}

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
