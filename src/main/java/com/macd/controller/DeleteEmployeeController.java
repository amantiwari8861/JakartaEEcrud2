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

@WebServlet("/deleteEmployee")
public class DeleteEmployeeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		if(session!=null)
		{
			Boolean isLoggedIn=(Boolean)session.getAttribute("isLoggedIn");
			if(isLoggedIn!=null && isLoggedIn==true)
			{
				EmployeeDao dao=new EmployeeDaoImpl();
				int empId=Integer.parseInt(request.getParameter("id"));
				boolean deleteEmpById = dao.deleteEmpById(empId);
				if(deleteEmpById)
				{
					request.setAttribute("successMsg","employee deleted succesfully!");
				}
				else
				{
					request.setAttribute("errMsg","unable to delete employee!");
				}
				request.getRequestDispatcher("pages/admin/dashboard.jsp").forward(request, response);
			}
			
		}
		else
		{
			request.setAttribute("errMsg","kindly login again!");
			request.getRequestDispatcher("pages/login.jsp").forward(request, response);

		}
		
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
