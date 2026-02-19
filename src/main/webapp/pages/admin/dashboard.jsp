<%@page import="java.util.List"%>
<%@page import="com.macd.dao.impl.EmployeeDaoImpl"%>
<%@page import="com.macd.dao.EmployeeDao"%>
<%@page import="com.macd.entity.Employee"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isErrorPage="false" errorPage="../error.jsp"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>


<!doctype html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Home</title>
<jsp:include page="/components/allcdns.jsp"></jsp:include>
<link rel="stylesheet"
	href="https://cdn.datatables.net/2.3.7/css/dataTables.bootstrap5.css">
</head>
<body>
	<%
%>
	<jsp:include page="/components/navbar.jsp"></jsp:include>

	<%
	Employee e = (Employee) session.getAttribute("auth_user");
	if (e == null) {
		request.setAttribute("errMsg", "kindly Login first!");
		System.out.print("emp is null!");
		//request.getRequestDispatcher("/pages/login.jsp").forward(request, response);
		throw new RuntimeException("Login kro pehle!");
	}
	EmployeeDao dao = new EmployeeDaoImpl();
	String[] COLUMNS = dao.getAllColumns();
	List<Employee> employees = dao.getAllEmployee();
	request.setAttribute("employees", employees);
	request.setAttribute("COLUMNS", COLUMNS);

	%>


	<h1>
		Hello,
		<%=e.getName()%>
		at dashboard! ${1+2}
		<c:out value="hiii"></c:out>
	</h1>
	<div class='container overflow-x-auto'>
		<jsp:include page="../../components/alert.jsp"></jsp:include>
		<table id="emp_table" class="table table-striped">
			<thead class="table-dark">
				<tr>
					<c:forEach var="col" items="${COLUMNS}">
						<!-- Skip password column -->
						<c:if test="${not (fn:toLowerCase(col) eq 'password')}">
							<th title="${col}">
								<!-- If length > 8, truncate --> 
								<c:choose>
									<c:when test="${fn:length(col) > 8}">
				                        ${fn:substring(col, 0, 8)}..
				                    </c:when>
									<c:otherwise>
				                        ${col}
				                    </c:otherwise>
								</c:choose>
							</th>
						</c:if>
					</c:forEach>

					<th>Actions</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="emp" items="${employees}">
					<tr>
						<td>${emp.id}</td>
						<td>${emp.name}</td>
						<td>${emp.gender}</td>
						<td>${emp.performanceScore}</td>
						<td>${emp.salaryPa}</td>
						<td>${emp.mobileNo}</td>
						<td>${emp.married}</td>
						<td>${emp.dob}</td>
						<td>${emp.joinedAt}</td>
						<td>${emp.email}</td>
						<%-- <td>${emp.password}</td> --%>
						<td>
							<button class="btn btn-primary editBtn" data-bs-toggle="modal"
								data-bs-target="#editModal">Edit</button> <!-- Build URL safely -->
							<c:url var="deleteUrl" value="/deleteEmployee">
								<c:param name="id" value="${emp.id}" />
							</c:url> <a href="${deleteUrl}">
								<button class="btn btn-danger">Delete</button>
						</a>
						</td>
					</tr>
				</c:forEach>

			</tbody>
		</table>
	</div>

	<!-- Modal -->
	<div class="modal fade" id="editModal" data-bs-backdrop="static"
		data-bs-keyboard="false" tabindex="-1"
		aria-labelledby="staticBackdropLabel" aria-hidden="true">
		<form action="<%=request.getContextPath()%>/editEmployee"
			method="post" onsubmit="closeEditModal()">
			<script>
			function closeEditModal() {
			    const modalElement = document.getElementById('editModal');
			    const modalInstance = bootstrap.Modal.getInstance(modalElement);
			    modalInstance.hide();
			}
			</script>
			<div class="modal-dialog">
				<div class="modal-content">

					<div class="modal-header">
						<h1 class="modal-title fs-5" id="staticBackdropLabel">Edit
							Employee</h1>
						<button type="button" class="btn-close" data-bs-dismiss="modal"
							aria-label="Close"></button>
					</div>
					<div class="modal-body">
						<jsp:include page="/components/alert.jsp"></jsp:include>
						<div class="row g-3">
							<!-- Id -->
							<div class="col-md-6">
								<div class="form-floating">
									<input type="text" class="form-control" id="id" readonly
										disabled> <label for="name">Id</label> <input
										type='hidden' id="uid" name="id">
								</div>
							</div>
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
										pattern="[0-9]{10}" name="mobileNo"
										placeholder="Mobile Number" required> <label
										for="mobileNo">Mobile Number</label>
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
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary"
							data-bs-dismiss="modal">Close</button>
						<button type="submit" class="btn btn-primary">save</button>
					</div>
				</div>
			</div>
		</form>
	</div>


	<jsp:include page="/components/footer.jsp"></jsp:include>
	<jsp:include page="/components/allscripts.jsp"></jsp:include>
	<script src="https://cdn.datatables.net/2.3.7/js/dataTables.js"></script>
	<script
		src="https://cdn.datatables.net/2.3.7/js/dataTables.bootstrap5.js"></script>
	<script type="text/javascript">
		new DataTable('#emp_table');
        const editBtnArr=document.querySelectorAll(".editBtn");
        for (const element of editBtnArr) {
            element.addEventListener("click",fillModal);
        }

        function fillModal(e) {

            const tr = e.target.closest("tr");
            const tdArr = tr.children;

            const id = tdArr[0].textContent.trim();
            const name = tdArr[1].textContent.trim();
            const gender = tdArr[2].textContent.trim();
            const performance = tdArr[3].textContent.trim();
            const salary = tdArr[4].textContent.trim();
            const mobile = tdArr[5].textContent.trim();
            const isMarried = tdArr[6].textContent.trim();
            const dob = tdArr[7].textContent.trim();
            const email = tdArr[9].textContent.trim();

            // Fill text fields
            document.querySelector("#id").value = id;
            document.querySelector("#uid").value = id;
            document.querySelector("#name").value = name;
            document.querySelector("#mobileNo").value = mobile;
            // Set Gender radio
            const genderRadios = document.querySelectorAll("input[name='gender']");
            genderRadios.forEach(radio => {
                radio.checked = radio.value === gender;
            });

            // Set Married checkbox
            document.querySelector("#isMarried").checked =
                isMarried.toLowerCase() === "true";
            document.querySelector("#salaryPa").value = salary;
            document.querySelector("#performanceScore").value = performance;

            // Set DOB (must be yyyy-mm-dd)
            document.querySelector("#dob").value = dob;


        }


	</script>

</body>
</html>