<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Token Validation</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f0f2f5;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }
        .token-container {
            background-color: white;
            padding: 2rem;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            width: 100%;
            max-width: 500px;
        }
        .simpaisa-heading {
            color: #1877f3;
            font-size: 2.5rem;
            font-weight: bold;
            text-align: center;
            margin-bottom: 1.5rem;
        }
        .form-group {
            margin-bottom: 1rem;
        }
        label {
            display: block;
            margin-bottom: 0.5rem;
            color: #444;
        }
        textarea {
            width: 100%;
            padding: 0.75rem;
            border: 1px solid #ddd;
            border-radius: 6px;
            min-height: 100px;
            resize: vertical;
            font-family: monospace;
            font-size: 0.9rem;
        }
        button {
            background-color: #1877f3;
            color: white;
            padding: 0.75rem;
            border: none;
            border-radius: 6px;
            width: 100%;
            cursor: pointer;
            font-size: 1rem;
            font-weight: bold;
        }
        button:hover {
            background-color: #166fe5;
        }
        .error-message {
            color: #dc3545;
            margin-bottom: 1rem;
            font-size: 0.9rem;
        }
    </style>
</head>
<body>
    <div class="token-container">
        <div class="simpaisa-heading">Simpaisa</div>

        <div class="error-message"></div>

        <form onsubmit="submitForm(event)">
            <div class="form-group">
                <label for="token">JWT Token</label>
                <textarea id="token" name="token" required placeholder="Paste your JWT token here..."></textarea>
            </div>

            <button type="submit">Validate Token</button>
        </form>
    </div>
<script>
      function submitForm(event) {
               event.preventDefault();

               // Get the token value and trim any whitespace
               const token = document.getElementById('token').value.trim();

               // Make the fetch request with proper headers
               fetch('/validate-token', {
                   method: 'POST',
                   headers: new Headers({
                       'Content-Type': 'application/json',
                       'Authorization': `Bearer ${token}`, // Correctly format the Bearer token
                       'Accept': 'application/json'
                   })
               })
               .then(response => {
                   if (!response.ok) {
                       throw new Error('Invalid token or expired');
                   }
                   // If valid, store token and redirect
                   localStorage.setItem('jwt_token', token);
                   window.location.href = '/home';
               })
               .catch(error => {
                   document.querySelector('.error-message').textContent = error.message;
               });
           }
    </script>
</body>
</html>