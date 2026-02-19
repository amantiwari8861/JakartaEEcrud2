package com.macd.controller;

import java.io.IOException;
import java.time.LocalDate;

import com.macd.dao.EmployeeDao;
import com.macd.dao.impl.EmployeeDaoImpl;
import com.macd.entity.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editEmployee")
public class EditEmployeeController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		
		EmployeeDao dao=new EmployeeDaoImpl();
		
		// ===== Read parameters safely =====
		String id = req.getParameter("id");
		if(!isBlank(id))
		{
			Employee empById = dao.getEmpById(Integer.parseInt(id));
			String name = req.getParameter("name");
			String gender = req.getParameter("gender");
			String dob = req.getParameter("dob");
			String mobileNo = req.getParameter("mobileNo");
			String salaryPa = req.getParameter("salaryPa");
			String performanceScore = req.getParameter("performanceScore");
			boolean isMarried=req.getParameter("isMarried") != null;
			// ===== Mandatory field validation =====
			if (isBlank(name) || isBlank(gender) || isBlank(dob) || isBlank(mobileNo) || isBlank(salaryPa)
					|| isBlank(performanceScore) ) {
				
				req.setAttribute("errMsg", "All mandatory fields are required.");
				req.getRequestDispatcher("pages/admin/dashboard.jsp").forward(req, res);
				return;
			}
			
			// ===== Numeric validation =====
			try {
				empById.setDob(LocalDate.parse(dob));
				empById.setMobileNo(Long.parseLong(mobileNo));
				empById.setSalaryPa(Double.parseDouble(salaryPa));
				empById.setPerformanceScore(Float.parseFloat(performanceScore));
				empById.setName(name);
				empById.setGender(gender.charAt(0));
				empById.setMarried(isMarried);
				boolean isUpdated = dao.updateEmployee(Integer.parseInt(id), empById);
				if (isUpdated) {
					req.setAttribute("successMsg", "employee updated succesfully!");
				} else {
					req.setAttribute("errMsg", "unable to update employee!");
				}
				
			} catch (NumberFormatException ex) {
				req.setAttribute("errMsg", "Invalid numeric input detected.");
				return;
			}
			req.getRequestDispatcher("pages/admin/dashboard.jsp").forward(req, res);
		}
	}

	// ===== Utility method =====
	private boolean isBlank(String value) {
		return value == null || value.trim().isEmpty();
	}

}
