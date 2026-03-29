<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register</title>
    <style>
        /* Existing styles */
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f5f5f5;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0;
            padding: 20px;
        }

        .container {
            width: 100%;
            max-width: 400px;
            text-align: center;
        }

        /* Simpaisa heading style */
        .simpaisa-heading {
            color: #1877f3;
            font-size: 3rem;
            font-weight: bold;
            margin-bottom: 20px;
        }

        /* Rest of existing styles */
        h2 {
            color: #333;
            margin-bottom: 30px;
            font-size: 24px;
        }

        form {
            display: flex;
            flex-direction: column;
            gap: 20px;
        }

        .form-group {
            text-align: left;
        }

        label {
            display: block;
            color: #666;
            margin-bottom: 5px;
            font-size: 14px;
        }

        input {
            width: 100%;
            padding: 8px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 14px;
            box-sizing: border-box;
        }

        input:focus {
            outline: none;
            border-color: #4CAF50;
        }

        button {
            background-color: #007bff;
            color: white;
            padding: 10px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 14px;
            width: 100%;
        }

        button:hover {
            background-color: #007bff;
        }

        .login-link {
            margin-top: 20px;
            font-size: 14px;
            color: #666;
        }

        .login-link a {
            color: #4CAF50;
            text-decoration: none;
            margin-left: 5px;
        }

        .password-toggle {
            position: absolute;
            right: 10px;
            top: 32px;
            cursor: pointer;
            color: #666;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="simpaisa-heading">Simpaisa</div>
        <h2>Create Account</h2>
        <form:form action="${pageContext.request.contextPath}/api/auth/register" method="POST" modelAttribute="registerRequest">
            <div class="form-group">
                <label for="firstname">First Name</label>
                <form:input path="firstname" id="firstname" required="true" />
            </div>

            <div class="form-group">
                <label for="lastname">Last Name</label>
                <form:input path="lastname" id="lastname" required="true" />
            </div>

            <div class="form-group">
                <label for="email">Email</label>
                <form:input path="email" type="email" id="email" required="true" />
            </div>

            <div class="form-group" style="position: relative;">
                <label for="password">Password</label>
                <form:password path="password" id="password" required="true" />
                <i class="password-toggle" id="togglePassword" style="cursor: pointer;">👁</i>
            </div>

            <button type="submit">Register</button>
        </form:form>

        <div class="login-link">
            Already have an account?<a href="${pageContext.request.contextPath}/login">Log in</a>
        </div>
    </div>

    <script>
        document.getElementById('togglePassword').addEventListener('click', function() {
            const passwordInput = document.getElementById('password');
            const type = passwordInput.getAttribute('type') === 'password' ? 'text' : 'password';
            passwordInput.setAttribute('type', type);
            this.textContent = type === 'password' ? '👁' : '👁‍🗨';
        });
    </script>
</body>
</html>