<script>
    // Check if token exists on page load
    window.onload = function() {
        const token = localStorage.getItem('jwt_token');
        if (!token) {
            window.location.href = '/token';
        }
    }

    function logout() {
        // Clear token from localStorage
        localStorage.removeItem('jwt_token');
        // Redirect to token validation page
        window.location.href = '/token';
    }

    function navigateToWorkersPage() {
        // Navigate to the workers page
        window.location.href = '/workers/search';
    }
     function navigateToLedger() {
            // Navigate to the ledger report
            window.location.href = '/ledger/report';
     }
       function navigateToExpenses() {
                 // Navigate to the Expenses
                 window.location.href = '/expenses/filter';
          }
</script>

<!-- footer.jsp -->
<footer style="text-align: center; padding: 1rem; background-color: #f8f9fa; color: #444; margin-top: 2rem;">
    <p>© 2025 Simpaisa. All rights reserved.</p>
</footer>
