<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ taglib prefix="c" uri="jakarta.tags.core" %>
	
<!doctype html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>OTP Verification</title>
<jsp:include page="/components/allcdns.jsp" />
</head>

<body>
<jsp:include page="/components/navbar.jsp" />

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-5">

            <div class="card shadow">
                <div class="card-body text-center">

                    <h4 class="mb-3">Verify Your Account</h4>
                    <p class="text-muted">Enter the 6-digit OTP sent to your email</p>

                    <form action="${pageContext.request.contextPath}/verifyOtp" method="post">
                        
                        <div class="mb-3">
                            <input 
                                type="text" 
                                name="userOtp"
                                maxlength="6"
                                pattern="[0-9]{6}"
                                class="form-control text-center fs-4"
                                placeholder="------"
                                required>
                        </div>

                        <button type="submit" class="btn btn-primary w-100">
                            Verify OTP
                        </button>

                    </form>

                    <c:if test="${not empty errMsg}">
                        <p class="text-danger mt-2">${errMsg}</p>
                    </c:if>

                </div>
            </div>

        </div>
    </div>
</div>

<jsp:include page="/components/footer.jsp" />
<jsp:include page="/components/allscripts.jsp" />
</body>
</html>
