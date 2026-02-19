<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Employee Registration</title>

<jsp:include page="/components/allcdns.jsp"></jsp:include>

<style>
body {
	min-height: 100vh;
	background: linear-gradient(135deg, #667eea, #764ba2);
	background-repeat: no-repeat;
	background-size: cover;
}

.register-card {
	border: none;
	border-radius: 1rem;
	box-shadow: 0 20px 40px rgba(0, 0, 0, 0.2);
}

.register-card .card-body {
	padding: 2.5rem;
}

.register-title {
	font-weight: 600;
	margin-bottom: 2rem;
	text-align: center;
}

.form-control, .form-select {
	border-radius: 0.5rem;
}

.btn-register {
	border-radius: 0.5rem;
	padding: 0.65rem;
	font-weight: 500;
}

.small-link {
	text-decoration: none;
	font-size: 0.9rem;
}
</style>
</head>

<body>
	<jsp:include page="/components/navbar.jsp"></jsp:include>

	<div class="container d-flex justify-content-center mt-5 mb-5">
		<div class="col-lg-9 col-xl-8">
			<div class="card register-card">
				<div class="card-body">

					<h3 class="register-title">Employee Registration</h3>
					<jsp:include page="/components/alert.jsp"></jsp:include>

					<form action="<%=request.getContextPath()%>/registerEmployee" method="post">

						<div class="row g-3">

							<!-- Name -->
							<div class="col-md-6">
								<div class="form-floating">
									<input type="text" class="form-control" id="name" name="name"
										placeholder="Full Name" required> <label for="name">Full
										Name</label>
								</div>
							</div>

							<!-- Mobile -->
							<div class="col-md-6">
								<div class="form-floating">
									<input type="tel" class="form-control" id="mobileNo"
										name="mobileNo" placeholder="Mobile Number" required>
									<label for="mobileNo">Mobile Number</label>
								</div>
							</div>

							<!-- Email -->
							<div class="col-md-6">
								<div class="form-floating">
									<input type="email" class="form-control" id="email"
										name="email" placeholder="someone@domain.com" required>
									<label for="email">Email</label>
								</div>
							</div>
							<!-- Password -->
							<div class="col-md-6">
								<div class="form-floating">
									<input type="password" class="form-control" id="password"
										name="password" placeholder="password" required> <label
										for="password">Password</label>
								</div>
							</div>

							<!-- Gender -->
							<div class="col-md-6">
								<label class="form-label fw-semibold">Gender</label>
								<div class="mt-1">
									<div class="form-check form-check-inline">
										<input class="form-check-input" type="radio" name="gender"
											value="M" required> <label class="form-check-label">Male</label>
									</div>
									<div class="form-check form-check-inline">
										<input class="form-check-input" type="radio" name="gender"
											value="F"> <label class="form-check-label">Female</label>
									</div>
									<!-- Married -->
									<div class="form-check form-check-inline">
										<input class="form-check-input" type="checkbox" id="isMarried"
											name="isMarried"> <label
											class="form-check-label fw-semibold" for="isMarried">
											Married </label>
									</div>
								</div>

							</div>

							<!-- DOB -->
							<div class="col-md-6">
								<div class="form-floating">
									<input type="date" class="form-control" id="dob" name="dob"
										required> <label for="dob">Date of Birth</label>
								</div>
							</div>

							<!-- Salary -->
							<div class="col-md-6">
								<div class="form-floating">
									<input type="number" step="0.01" class="form-control"
										id="salaryPa" name="salaryPa" placeholder="Annual Salary"
										required> <label for="salaryPa">Annual Salary
										(₹)</label>
								</div>
							</div>

							<!-- Performance -->
							<div class="col-md-6">
								<div class="form-floating">
									<input type="number" step="0.1" class="form-control"
										id="performanceScore" name="performanceScore"
										placeholder="Performance Score" required> <label
										for="performanceScore">Performance Score</label>
								</div>
							</div>



						</div>

						<!-- Submit -->
						<div class="d-grid mt-4">
							<button type="submit" class="btn btn-success btn-register">
								Register Employee</button>
						</div>

						<!-- Login Redirect -->
						<p class="text-center mt-3 mb-0">
							Already registered? <a href="login.jsp"
								class="small-link fw-semibold">Login</a>
						</p>

					</form>

				</div>
			</div>
		</div>
	</div>

	<jsp:include page="/components/allscripts.jsp"></jsp:include>
</body>
</html>
