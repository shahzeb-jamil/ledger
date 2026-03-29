<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Simpaisa - Home</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            background-color: #f0f2f5;
        }


        .main-content {
            max-width: 1200px;
            margin: 2rem auto;
            padding: 0 1rem;
        }

        .welcome-section {
            background-color: white;
            border-radius: 8px;
            padding: 2rem;
            margin-bottom: 2rem;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }

        .welcome-section h1 {
            color: #1877f3;
            margin-top: 0;
        }

        .dashboard-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 1.5rem;
        }

        .dashboard-card {
            background-color: white;
            border-radius: 8px;
            padding: 1.5rem;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            cursor: pointer;
        }

        .dashboard-card:hover {
            background-color: #f8f9fa;
        }

        .dashboard-card h2 {
            color: #444;
            margin-top: 0;
        }

        .logout-btn {
            background-color: #dc3545;
            color: white;
            padding: 0.5rem 1rem;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }

        .logout-btn:hover {
            background-color: #c82333;
        }
    </style>
</head>
<body>
    <!-- Include Header -->
    <jsp:include page="header.jsp" />

    <div class="main-content">
        <section class="welcome-section">
            <h1>Welcome to Simpaisa</h1>
            <p>Manage your transactions and view your account details here.</p>
        </section>

        <div class="dashboard-grid">
           <div class="dashboard-card" onclick="navigateToLedger()">
                <h2>Ledger Report</h2>
                <p>View your monthly ledger report.</p>
            </div>
            <div class="dashboard-card" onclick="navigateToExpenses()">
                <h2>Expenses</h2>
                <p>Check Employee Expenses.</p>
            </div>
            <div class="dashboard-card" onclick="navigateToWorkersPage()">
                <h2>Users</h2>
                <p>Access all users.</p>
            </div>
        </div>
    </div>

    <!-- Include Footer -->
    <jsp:include page="footer.jsp" />
</body>
</html>
