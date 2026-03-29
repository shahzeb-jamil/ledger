<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Expense Tracker</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/toastr@2.1.4/build/toastr.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <jsp:include page="header.jsp" />
    <div class="container-fluid">
        <h1 class="text-center my-4">Expense Tracker</h1>

        <!-- Department Selection -->
        <div class="row mb-4">
            <div class="col-md-6 offset-md-3">
                <form action="${pageContext.request.contextPath}/expenses/filter" method="get" class="d-flex align-items-center">
                    <select name="department" class="form-select me-2" onchange="this.form.submit()">
                        <option value="">All Departments</option>
                        <c:forEach var="dept" items="${departments}">
                            <option value="${dept}" ${selectedDepartment == dept ? 'selected' : ''}>${dept}</option>
                        </c:forEach>
                    </select>
                </form>
            </div>
        </div>

        <!-- New Expense Button -->
        <div class="row mb-4">
            <div class="col-12 text-end">
                <button type="button" class="btn btn-success" data-bs-toggle="modal" data-bs-target="#newExpenseModal">
                    New Expense
                </button>
            </div>
        </div>

        <!-- Expenses Table -->
        <div class="table-responsive">
            <table class="table table-striped table-hover table-bordered">
                <thead>
                    <tr>
                        <th>Date</th>
                        <th>Employee Name</th>
                        <th>Department</th>
                        <th>Description</th>
                        <th>Amount</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="expense" items="${expenses}">
                        <tr>
                            <td><fmt:formatDate value="${expense.entryDate}" pattern="MM/dd/yyyy"/></td>
                            <td>${expense.employeeName}</td>
                            <td>${expense.department}</td>
                            <td>${expense.description}</td>
                            <td><fmt:formatNumber value="${expense.amount}" type="currency"/></td>
                            <td>
                                <div class="btn-group">
                                    <button type="button" class="btn btn-sm btn-primary edit-expense-btn"
                                            data-id="${expense.id}"
                                            data-employee="${expense.employeeName}"
                                            data-department="${expense.department}"
                                            data-description="${expense.description}"
                                            data-amount="${expense.amount}">
                                        Edit
                                    </button>
                                    <button type="button" class="btn btn-sm btn-danger delete-expense-btn"
                                            data-id="${expense.id}">
                                        Delete
                                    </button>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>

        <!-- New Expense Modal -->
        <div class="modal fade" id="newExpenseModal" tabindex="-1">
            <div class="modal-dialog">
                <div class="modal-content rounded-3 shadow">
                    <div class="modal-header border-bottom p-3">
                        <h5 class="modal-title fw-bold">New Expense Entry</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body p-4">
                        <form id="expenseForm" action="${pageContext.request.contextPath}/expenses/new" method="post">
                            <div class="mb-4">
                                <label for="department" class="form-label text-muted">Department</label>
                                <select class="form-select shadow-sm"
                                        id="department"
                                        name="department"
                                        required>
                                    <option value="">Select Department</option>
                                    <c:forEach var="dept" items="${departments}">
                                        <option value="${dept}">${dept}</option>
                                    </c:forEach>
                                </select>
                            </div>

                            <div class="mb-4">
                                <label for="employeeName" class="form-label text-muted">Employee Email</label>
                                <input type="text"
                                       class="form-control shadow-sm"
                                       id="employeeName"
                                       name="employeeName"
                                       list="workersList"
                                       required>
                                <datalist id="workersList">
                                    <c:forEach var="worker" items="${workers}">
                                        <option value="${worker.email}" data-department="${worker.department}">
                                            ${worker.firstName} ${worker.lastName} - ${worker.email}
                                        </option>
                                    </c:forEach>
                                </datalist>
                            </div>

                            <div class="mb-4">
                                <label for="description" class="form-label text-muted">Description</label>
                                <textarea class="form-control shadow-sm"
                                          id="description"
                                          name="description"
                                          rows="3"
                                          required></textarea>
                            </div>
                            <div class="mb-4">
                                <label for="amount" class="form-label text-muted">Amount ($)</label>
                                <input type="number"
                                       class="form-control shadow-sm"
                                       id="amount"
                                       name="amount"
                                       step="0.01"
                                       min="0"
                                       required>
                            </div>
                            <div class="d-flex justify-content-end gap-2 pt-3">
                                <button type="button" class="btn btn-light px-4" data-bs-dismiss="modal">Close</button>
                                <button type="submit" class="btn btn-primary px-4">Submit</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>

        <!-- Edit Expense Modal -->
        <div class="modal fade" id="editExpenseModal" tabindex="-1">
            <div class="modal-dialog">
                <div class="modal-content rounded-3 shadow">
                    <div class="modal-header border-bottom p-3">
                        <h5 class="modal-title fw-bold">Edit Expense Entry</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body p-4">
                        <form id="editExpenseForm" action="${pageContext.request.contextPath}/expenses/update" method="post">
                            <input type="hidden" id="editExpenseId" name="id">
                            <div class="mb-4">
                                <label for="editDepartment" class="form-label text-muted">Department</label>
                                <select class="form-select shadow-sm"
                                        id="editDepartment"
                                        name="department"
                                        required>
                                    <option value="">Select Department</option>
                                    <c:forEach var="dept" items="${departments}">
                                        <option value="${dept}">${dept}</option>
                                    </c:forEach>
                                </select>
                            </div>

                            <div class="mb-4">
                                <label for="editEmployeeName" class="form-label text-muted">Employee Email</label>
                                <input type="text"
                                       class="form-control shadow-sm"
                                       id="editEmployeeName"
                                       name="employeeName"
                                       list="editWorkersList"
                                       required>
                                <datalist id="editWorkersList">
                                    <c:forEach var="worker" items="${workers}">
                                        <option value="${worker.email}" data-department="${worker.department}">
                                            ${worker.firstName} ${worker.lastName} - ${worker.email}
                                        </option>
                                    </c:forEach>
                                </datalist>
                            </div>

                            <div class="mb-4">
                                <label for="editDescription" class="form-label text-muted">Description</label>
                                <textarea class="form-control shadow-sm"
                                          id="editDescription"
                                          name="description"
                                          rows="3"
                                          required></textarea>
                            </div>
                            <div class="mb-4">
                                <label for="editAmount" class="form-label text-muted">Amount ($)</label>
                                <input type="number"
                                       class="form-control shadow-sm"
                                       id="editAmount"
                                       name="amount"
                                       step="0.01"
                                       min="0"
                                       required>
                            </div>
                            <div class="d-flex justify-content-end gap-2 pt-3">
                                <button type="button" class="btn btn-light px-4" data-bs-dismiss="modal">Cancel</button>
                                <button type="submit" class="btn btn-primary px-4">Update</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <jsp:include page="footer.jsp" />

    <!-- Scripts -->
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.6.0/dist/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/toastr@2.1.4/build/toastr.min.js"></script>

    <script>
        // Function to fetch workers by department
        async function fetchWorkersByDepartment(department) {
            try {
                let url = '${pageContext.request.contextPath}/expenses/workers';
                if (department) {
                    url = url + '?department=' + department;
                }
                const response = await fetch(url);
                if (!response.ok) throw new Error('Failed to fetch workers');
                return await response.json();
            } catch (error) {
                console.error('Error fetching workers:', error);
                return [];
            }
        }

        async function updateEmailOptions(department, listId = 'workersList') {
            try {
                let url = '${pageContext.request.contextPath}/expenses/workers';
                if (department) {
                    url = url + '?department=' + department;
                }
                const response = await fetch(url);
                if (!response.ok) throw new Error('Failed to fetch workers');

                const workers = await response.json();
                const workersList = document.getElementById(listId);

                // Clear existing options
                workersList.innerHTML = '';

                // Add new options based on department
                workers.forEach(worker => {
                    const option = document.createElement('option');
                    option.value = worker.email;
                    option.setAttribute('data-department', worker.department);
                    option.textContent = `${worker.firstName} ${worker.lastName} - ${worker.email}`;
                    workersList.appendChild(option);
                });
            } catch (error) {
                console.error('Error updating email options:', error);
            }
        }

        // Add event listener to department select
        document.getElementById('department').addEventListener('change', function() {
            const selectedDepartment = this.value;
            if (selectedDepartment) {
                updateEmailOptions(selectedDepartment);
            }
            // Clear the current employee selection
            document.getElementById('employeeName').value = '';
        });

        // Add the same for edit form
        document.getElementById('editDepartment').addEventListener('change', function() {
            const selectedDepartment = this.value;
            if (selectedDepartment) {
                updateEmailOptions(selectedDepartment, 'editWorkersList');
            }
            // Clear the current employee selection
            document.getElementById('editEmployeeName').value = '';
        });

        // Add event listener to employee input field for focus
        document.getElementById('employeeName').addEventListener('focus', function() {
            const selectedDepartment = document.getElementById('department').value;
            if (selectedDepartment) {
                updateEmailOptions(selectedDepartment);
            }
        });

        // Add event listener to edit employee input field for focus
        document.getElementById('editEmployeeName').addEventListener('focus', function() {
            const selectedDepartment = document.getElementById('editDepartment').value;
            if (selectedDepartment) {
                updateEmailOptions(selectedDepartment, 'editWorkersList');
            }
        });

        // Initialize when modal opens
        document.getElementById('newExpenseModal').addEventListener('show.bs.modal', function() {
            const departmentSelect = document.getElementById('department');
            const employeeInput = document.getElementById('employeeName');

            // Reset form fields
            departmentSelect.value = '';
            employeeInput.value = '';
        });

        // Edit button click handler
        $(document).on('click', '.edit-expense-btn', function() {
            const btn = $(this);

            // Get data from button attributes
            $('#editExpenseId').val(btn.data('id'));
            $('#editEmployeeName').val(btn.data('employee'));
            $('#editDepartment').val(btn.data('department'));
            $('#editDescription').val(btn.data('description'));
            $('#editAmount').val(btn.data('amount'));

            // Show the modal
            $('#editExpenseModal').modal('show');
        });

        // Delete button click handler
        $(document).on('click', '.delete-expense-btn', function() {
            const expenseId = $(this).data('id');
            if (confirm("Are you sure you want to delete this expense?")) {
                const form = $('<form>')
                    .attr('method', 'post')
                    .attr('action', `${pageContext.request.contextPath}/expenses/delete`)
                    .append($('<input>').attr('type', 'hidden').attr('name', 'expenseId').val(expenseId));

                form.appendTo('body').submit();
            }
        });
    </script>
</body>
</html>