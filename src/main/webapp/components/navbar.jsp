<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<nav class="navbar navbar-expand-lg bg-body-tertiary" data-bs-theme="dark">
	<div class="container-fluid">

		<a class="navbar-brand" href="<c:url value='/'/>">eCom</a>

		<button class="navbar-toggler" type="button" data-bs-toggle="collapse"
			data-bs-target="#navbarSupportedContent"
			aria-controls="navbarSupportedContent" aria-expanded="false"
			aria-label="Toggle navigation">
			<span class="navbar-toggler-icon"></span>
		</button>

		<div class="collapse navbar-collapse" id="navbarSupportedContent">
			<ul class="navbar-nav me-auto mb-2 mb-lg-0">

				<li class="nav-item">
					<a class="nav-link active"
					   aria-current="page"
					   href="<c:url value='/index.jsp'/>">
					   Home
					</a>
				</li>

				<li class="nav-item">
					<a class="nav-link"
					   href="<c:url value='/pages/about.jsp'/>">
					   About
					</a>
				</li>

				<li class="nav-item">
					<a class="nav-link"
					   href="<c:url value='/pages/contact.jsp'/>">
					   Contact Us
					</a>
				</li>

				<li class="nav-item dropdown">
					<a class="nav-link dropdown-toggle"
					   href="#"
					   role="button"
					   data-bs-toggle="dropdown"
					   aria-expanded="false">
					   Services
					</a>
					<ul class="dropdown-menu">
						<li><a class="dropdown-item" href="#">Action</a></li>
						<li><a class="dropdown-item" href="#">Another action</a></li>
						<li><hr class="dropdown-divider"></li>
						<li><a class="dropdown-item" href="#">Something else here</a></li>
					</ul>
				</li>
			</ul>

			<div class="d-flex">
				<c:choose>

					<c:when test="${empty sessionScope.isLoggedIn or sessionScope.isLoggedIn == false}">
						<a href="<c:url value='/pages/login.jsp'/>">
							<button class="btn btn-primary">Login</button>
						</a>

						<a href="<c:url value='/pages/register.jsp'/>">
							<button class="btn btn-success ms-2">Register</button>
						</a>
					</c:when>

					<c:otherwise>
						<a href="<c:url value='/LogoutController'/>">
							<button class="btn btn-warning ms-2">Logout</button>
						</a>
					</c:otherwise>

				</c:choose>

			</div>

		</div>
	</div>
</nav>
