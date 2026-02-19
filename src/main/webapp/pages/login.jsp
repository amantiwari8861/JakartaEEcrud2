<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Login</title>
    <jsp:include page="/components/allcdns.jsp"></jsp:include>

  <style>
    body {
      min-height: 100vh;
      background: linear-gradient(135deg, #667eea, #764ba2);
      background-repeat:no-repeat;
      background-size:cover;
    }

    .login-card {
      border: none;
      border-radius: 1rem;
      box-shadow: 0 20px 40px rgba(0, 0, 0, 0.2);
    }

    .login-card .card-body {
      padding: 2.5rem;
    }

    .login-title {
      font-weight: 600;
      margin-bottom: 1.5rem;
      text-align: center;
    }

    .form-control {
      border-radius: 0.5rem;
    }

    .btn-login {
      border-radius: 0.5rem;
      padding: 0.6rem;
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

  <div class="container d-flex align-items-center justify-content-center mt-5">
    <div class="col-md-5 col-lg-4">
      <div class="card login-card">
        <div class="card-body">

          <h3 class="login-title">Welcome Back</h3>
			<jsp:include page="/components/alert.jsp"></jsp:include>
          <form action="<%=request.getContextPath()%>/LoginController" method="post">
            <!-- Email -->
            <div class="form-floating mb-3">
              <input type="email" class="form-control" name='email' id="email" placeholder="name@example.com" required>
              <label for="email">Email address</label>
            </div>

            <!-- Password -->
            <div class="form-floating mb-3">
              <input type="password" class="form-control" id="password" name='password' placeholder="Password" required>
              <label for="password">Password</label>
            </div>

            <!-- Remember Me -->
            <div class="d-flex justify-content-between align-items-center mb-3">
              <div class="form-check">
                <input class="form-check-input" type="checkbox" id="remember">
                <label class="form-check-label" for="remember">
                  Remember me
                </label>
              </div>
              <a href="#" class="small-link">Forgot password?</a>
            </div>

            <!-- Login Button -->
            <div class="d-grid mb-3">
              <button type="submit" class="btn btn-primary btn-login">
                Login
              </button>
            </div>

            <!-- Register -->
            <p class="text-center mb-0">
              Don’t have an account?
              <a href="#" class="small-link fw-semibold">Register</a>
            </p>

          </form>

        </div>
      </div>
    </div>
  </div>

    <jsp:include page="/components/allscripts.jsp"></jsp:include>
</body>
</html>
