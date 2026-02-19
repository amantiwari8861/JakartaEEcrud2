package com.macd.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.macd.entity.Employee;
import com.macd.util.EmailUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/registerEmployee")
public class RegisterEmployeeController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		// ===== Direct parameter conversion =====
		String name = req.getParameter("name");

		char gender = req.getParameter("gender").charAt(0);

		float performanceScore = Float.parseFloat(req.getParameter("performanceScore"));

		double salaryPa = Double.parseDouble(req.getParameter("salaryPa"));

		String email = req.getParameter("email");

		String password = req.getParameter("password");

		long mobileNo = Long.parseLong(req.getParameter("mobileNo"));

		boolean isMarried = req.getParameter("isMarried") != null;

		LocalDate dob = LocalDate.parse(req.getParameter("dob"));

		LocalDateTime joinedAt = LocalDateTime.now();

		Employee emp = new Employee();

		emp.setName(name);
		emp.setGender(gender);
		emp.setPerformanceScore(performanceScore);
		emp.setSalaryPa(salaryPa);
		emp.setEmail(email);
		emp.setPassword(password);
		emp.setMobileNo(mobileNo);
		emp.setMarried(isMarried);
		emp.setDob(dob);
		emp.setJoinedAt(joinedAt);
		
		HttpSession session = req.getSession();
		session.setAttribute("empToSave", emp);

		String otp = generateOtp();
		EmailUtil.sendEmail(email, "Verify your account!", otp);

		// Store OTP in session (NOT request)
		session.setAttribute("generatedOtp", otp);

		req.getRequestDispatcher("components/otp.jsp").forward(req, res);

	}
	
	private String generateOtp()
	{
		StringBuilder otp=new StringBuilder();
		for(int i=0;i<6;i++)
		{
			int num=(int)(10*Math.random());
			otp.append(num);
		}
		return otp.toString();
	}
	

}
