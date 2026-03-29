<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<style>
  .navbar {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 0.75rem 1rem;
    background-color: white;
    box-shadow: 0 1px 2px rgba(0, 0, 0, 0.05);
  }

  .navbar .logo {
    color: #1a73e8;
    text-decoration: none;
    font-size: 1.25rem;
    font-weight: 600;
  }

  .nav-links {
    display: flex;
    align-items: center;
    gap: 2rem;
  }

  .nav-links a {
    color: #333;
    text-decoration: none;
    font-size: 0.95rem;
  }

  .nav-links a:hover {
    color: #1a73e8;
  }

  .logout-btn {
    background-color: #dc3545;
    color: white;
    border: none;
    padding: 0.5rem 1rem;
    border-radius: 4px;
    cursor: pointer;
    font-size: 0.95rem;
  }

  .logout-btn:hover {
    background-color: #c82333;
  }
</style>

<div class="navbar">
    <a href="${pageContext.request.contextPath}/home" class="logo">Simpaisa</a>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/transactions">Transactions</a>
        <a href="${pageContext.request.contextPath}/profile">Profile</a>
        <form action="${pageContext.request.contextPath}/logout" method="POST" style="margin: 0">
            <button type="submit" class="logout-btn">Logout</button>
        </form>
    </div>
</div>