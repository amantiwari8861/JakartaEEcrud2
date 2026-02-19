package com.macd.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebFilter(urlPatterns = "/registerEmployee")
public class EmpRegValidationFilter extends HttpFilter implements Filter {

	private static final long serialVersionUID = 1L;

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse res = (HttpServletResponse) response;

		// ===== Read parameters safely =====
		String name = req.getParameter("name");
		String gender = req.getParameter("gender");
		String dob = req.getParameter("dob");
		String mobileNo = req.getParameter("mobileNo");
		String salaryPa = req.getParameter("salaryPa");
		String performanceScore = req.getParameter("performanceScore");
		String email = req.getParameter("email");
		String password = req.getParameter("password");

		// ===== Mandatory field validation =====
		if (isBlank(name) || isBlank(gender) || isBlank(dob) || isBlank(mobileNo) || isBlank(salaryPa)
				|| isBlank(performanceScore) || isBlank(email) || isBlank(password)) {

			req.setAttribute("errMsg", "All mandatory fields are required.");
			req.getRequestDispatcher("/register.jsp").forward(req, res);
			return;
		}

		// ===== Numeric validation =====
		try {
			Long.parseLong(mobileNo);
			Double.parseDouble(salaryPa);
			Float.parseFloat(performanceScore);
		} catch (NumberFormatException ex) {
			req.setAttribute("errMsg", "Invalid numeric input detected.");
			req.getRequestDispatcher("/register.jsp").forward(req, res);
			return;
		}

		// ===== Validation passed → continue chain =====
		chain.doFilter(request, response);
	}

	// ===== Utility method =====
	private boolean isBlank(String value) {
		return value == null || value.trim().isEmpty();
	}
}
