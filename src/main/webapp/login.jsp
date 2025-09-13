<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Hospital Login</title>
  <style>
    body {
      font-family: 'Segoe UI', sans-serif;
      background: url('hospital-bg.jpg') no-repeat center center fixed;
      background-size: cover;
      margin: 0;
      height: 100vh;
      display: flex;
      justify-content: center;
      align-items: center;
    }

    .login-box {
      width: 350px;
      background-color: rgba(255, 255, 255, 0.95);
      border-radius: 12px;
      padding: 30px;
      box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
      text-align: center;
    }

    .login-box img {
      width: 80px;
      margin-bottom: 10px;
    }

    .login-box h1 {
      font-size: 24px;
      color: #007BFF;
      margin-bottom: 20px;
    }

    .login-box label {
      display: block;
      text-align: left;
      margin-bottom: 5px;
      font-weight: bold;
      color: #333;
    }

    .login-box input[type="text"],
    .login-box input[type="password"] {
      width: 100%;
      padding: 10px;
      margin-bottom: 15px;
      border: 1px solid #ccc;
      border-radius: 6px;
      font-size: 14px;
    }

    .toggle-password {
      float: right;
      margin-top: -32px;
      margin-right: 10px;
      cursor: pointer;
      font-size: 12px;
      color: #007BFF;
    }

    .login-box input[type="submit"] {
      width: 100%;
      padding: 10px;
      background-color: #007BFF;
      color: white;
      border: none;
      border-radius: 6px;
      font-size: 16px;
      font-weight: bold;
      cursor: pointer;
      transition: 0.3s;
    }

    .login-box input[type="submit"]:hover {
      background-color: #0056b3;
    }

    .error-msg {
      color: red;
      font-size: 14px;
      margin-bottom: 15px;
    }
  </style>
</head>
<body>
  <div class="login-box">
    <!-- Replace logo.png with your hospital logo -->
    <img src="C:\Users\shrut\Downloads/logo.png" alt="Hospital Logo">
    <h1>Hospital Login</h1>

    <!-- Show error message if login fails -->
    <c:if test="${not empty errorMsg}">
      <div class="error-msg">${errorMsg}</div>
    </c:if>

    <form action="login" method="post">
      <label for="uname">Username</label>
      <input type="text" name="uname" id="uname" placeholder="Enter username" required>

      <label for="pwd">Password</label>
      <input type="password" name="pwd" id="pwd" placeholder="Enter password" required>
      <span class="toggle-password" onclick="togglePassword()">Show</span>

      <input type="submit" value="Login">
    </form>
  </div>

  <script>
    function togglePassword() {
      const pwdField = document.getElementById("pwd");
      const toggleBtn = document.querySelector(".toggle-password");
      if (pwdField.type === "password") {
        pwdField.type = "text";
        toggleBtn.textContent = "Hide";
      } else {
        pwdField.type = "password";
        toggleBtn.textContent = "Show";
      }
    }
  </script>
</body>
</html>
