<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Workers List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.8.0/font/bootstrap-icons.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/toastr@2.1.4/build/toastr.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <jsp:include page="header.jsp" />
    <div class="container-fluid">
        <h1 class="text-center my-4">Workers List</h1>

        <!-- Download buttons moved to top right -->
        <div class="row mb-2">
            <div class="col-12 d-flex justify-content-end">
                <a id="download-btn" href="${pageContext.request.contextPath}/workers/download/pdf" class="btn btn-outline-danger me-2" title="Download PDF">
                    <i class="bi bi-file-earmark-pdf-fill"></i> PDF
                </a>
                <a id="csv-btn" href="${pageContext.request.contextPath}/workers/download/csv" class="btn btn-outline-success" title="Download CSV">
                    <i class="bi bi-file-earmark-excel-fill"></i> CSV
                </a>
            </div>
        </div>

        <div class="row mb-4">
            <div class="col-12">
                <form action="${pageContext.request.contextPath}/workers/search" method="get" class="d-flex align-items-center">
                    <div class="flex-grow-1 me-2">
                        <input type="text" name="query" class="form-control"
                               placeholder="Search by Email"
                               value="${searchQuery}"
                               aria-label="Search workers">
                    </div>
                    <button class="btn btn-primary me-2" type="submit">Search</button>
                    <button type="button" class="btn btn-success" data-bs-toggle="modal" data-bs-target="#newReceiptModal">
                        New Receipt
                    </button>
                </form>
            </div>
        </div>

        <c:if test="${not empty error}">
            <div class="alert alert-danger" role="alert">
                ${error}
            </div>
        </c:if>

        <c:if test="${noResults && not empty searchQuery}">
            <div class="alert alert-danger" role="alert">
                Data Not Found for email: ${searchQuery}
            </div>
        </c:if>

        <c:choose>
            <c:when test="${not empty workers}">
                <div class="table-responsive">
                    <table class="table table-striped table-hover table-bordered">
                        <thead>
                            <tr>
                                <th>Name</th>
                                <th>Email</th>
                                <th>Department</th>
                                <th>Age</th>
                                <th>Hire Date</th>
                                <th>Performance</th>
                                <th>Address</th>
                                <th>Phone</th>
                                <th>Salary</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="worker" items="${workers}">
                                <tr>
                                    <td>${worker.firstName} ${worker.lastName}</td>
                                    <td>${worker.email}</td>
                                    <td>${worker.department}</td>
                                    <td>${worker.age}</td>
                                    <td>${worker.hireDate}</td>
                                    <td>${worker.performance}</td>
                                    <td>${worker.address}</td>
                                    <td>${worker.phoneNumber}</td>
                                    <td>${worker.salary}</td>
                                    <td>
                                        <div class="btn-group">
                                           <button type="button" class="btn btn-sm btn-primary edit-worker-btn"
                                                   data-id="${worker.id}"
                                                   data-firstname="${worker.firstName}"
                                                   data-lastname="${worker.lastName}"
                                                   data-email="${worker.email}"
                                                   data-department="${worker.department}"
                                                   data-age="${worker.age}"
                                                   data-hiredate="${worker.hireDate}"
                                                   data-performance="${worker.performance}"
                                                   data-address="${worker.address}"
                                                   data-phone="${worker.phoneNumber}"
                                                   data-salary="${worker.salary}">
                                               Edit
                                           </button>
                                            <button type="button" class="btn btn-sm btn-danger delete-worker-btn"
                                                    data-id="${worker.id}">
                                                Delete
                                            </button>
                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>

               <div class="text-center my-3">
                   <div class="btn-group" role="group">
                       <c:if test="${currentPage > 0}">
                           <a href="?query=${searchQuery}&page=${currentPage - 1}&size=${pageSize}" class="btn btn-primary">Previous</a>
                       </c:if>
                       <button class="btn btn-secondary" disabled>Page ${currentPage + 1} of ${totalPages}</button>
                       <c:if test="${currentPage < totalPages - 1}">
                           <a href="?query=${searchQuery}&page=${currentPage + 1}&size=${pageSize}" class="btn btn-primary">Next</a>
                       </c:if>
                   </div>
               </div>
            </c:when>
            <c:otherwise>
                <c:if test="${not empty searchQuery && !noResults}">
                    <div class="text-center">
                        <p>No data to display</p>
                    </div>
                </c:if>
            </c:otherwise>
        </c:choose>
    </div>

    <!-- New Receipt Modal -->
    <div class="modal fade" id="newReceiptModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content rounded-3 shadow">
                <div class="modal-header border-bottom p-3">
                    <h5 class="modal-title fw-bold">New Receipt Entry</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body p-4">
                    <form id="receiptForm" action="${pageContext.request.contextPath}/workers/new" method="post">
                        <div class="mb-3">
                            <label for="firstName" class="form-label text-muted">First Name</label>
                            <input type="text"
                                   class="form-control shadow-sm"
                                   id="firstName"
                                   name="firstName"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label for="lastName" class="form-label text-muted">Last Name</label>
                            <input type="text"
                                   class="form-control shadow-sm"
                                   id="lastName"
                                   name="lastName"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label for="email" class="form-label text-muted">Email</label>
                            <input type="email"
                                   class="form-control shadow-sm"
                                   id="email"
                                   name="email"
                                   required>
                        </div>

                        <div class="mb-3">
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

                        <div class="mb-3">
                            <label for="age" class="form-label text-muted">Age</label>
                            <input type="number"
                                   class="form-control shadow-sm"
                                   id="age"
                                   name="age"
                                   min="18"
                                   max="100"
                                   required>
                        </div>
                        <div class="mb-3">
                            <label for="hireDate" class="form-label text-muted">Hire Date</label>
                            <input type="date"
                                   class="form-control shadow-sm"
                                   id="hireDate"
                                   name="hireDate"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label for="address" class="form-label text-muted">Address</label>
                            <textarea class="form-control shadow-sm"
                                      id="address"
                                      name="address"
                                      rows="2"
                                      required></textarea>
                        </div>

                        <div class="mb-3">
                            <label for="phoneNumber" class="form-label text-muted">Phone Number</label>
                            <input type="tel"
                                   class="form-control shadow-sm"
                                   id="phoneNumber"
                                   name="phoneNumber"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label for="salary" class="form-label text-muted">Salary ($)</label>
                            <input type="number"
                                   class="form-control shadow-sm"
                                   id="salary"
                                   name="salary"
                                   step="0.01"
                                   min="0"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label for="performance" class="form-label text-muted">Performance</label>
                            <select class="form-select shadow-sm"
                                    id="performance"
                                    name="performance"
                                    required>
                                <option value="">Select Performance</option>
                                <option value="Excellent">Excellent</option>
                                <option value="Good">Good</option>
                                <option value="Average">Average</option>
                                <option value="Below Average">Below Average</option>
                                <option value="Poor">Poor</option>
                            </select>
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

    <!-- Edit Worker Modal -->
    <div class="modal fade" id="editWorkerModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content rounded-3 shadow">
                <div class="modal-header border-bottom p-3">
                    <h5 class="modal-title fw-bold">Edit Worker</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body p-4">
                    <form id="editWorkerForm" action="${pageContext.request.contextPath}/workers/update" method="post">
                        <input type="hidden" id="editWorkerId" name="id">

                        <div class="mb-3">
                            <label for="editFirstName" class="form-label text-muted">First Name</label>
                            <input type="text"
                                   class="form-control shadow-sm"
                                   id="editFirstName"
                                   name="firstName"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label for="editLastName" class="form-label text-muted">Last Name</label>
                            <input type="text"
                                   class="form-control shadow-sm"
                                   id="editLastName"
                                   name="lastName"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label for="editEmail" class="form-label text-muted">Email</label>
                            <input type="email"
                                   class="form-control shadow-sm"
                                   id="editEmail"
                                   name="email"
                                   required>
                        </div>

                        <div class="mb-3">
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

                        <div class="mb-3">
                            <label for="editAge" class="form-label text-muted">Age</label>
                            <input type="number"
                                   class="form-control shadow-sm"
                                   id="editAge"
                                   name="age"
                                   min="18"
                                   max="100"
                                   required>
                        </div>
                        <div class="mb-3">
                            <label for="editHireDate" class="form-label text-muted">Hire Date</label>
                            <input type="date"
                                   class="form-control shadow-sm"
                                   id="editHireDate"
                                   name="hireDate"
                                   required>
                        </div>


                        <div class="mb-3">
                            <label for="editAddress" class="form-label text-muted">Address</label>
                            <textarea class="form-control shadow-sm"
                                      id="editAddress"
                                      name="address"
                                      rows="2"
                                      required></textarea>
                        </div>

                        <div class="mb-3">
                            <label for="editPhoneNumber" class="form-label text-muted">Phone Number</label>
                            <input type="tel"
                                   class="form-control shadow-sm"
                                   id="editPhoneNumber"
                                   name="phoneNumber"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label for="editSalary" class="form-label text-muted">Salary ($)</label>
                            <input type="number"
                                   class="form-control shadow-sm"
                                   id="editSalary"
                                   name="salary"
                                   step="0.01"
                                   min="0"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label for="editPerformance" class="form-label text-muted">Performance</label>
                            <select class="form-select shadow-sm"
                                    id="editPerformance"
                                    name="performance"
                                    required>
                                <option value="">Select Performance</option>
                                <option value="Excellent">Excellent</option>
                                <option value="Good">Good</option>
                                <option value="Average">Average</option>
                                <option value="Below Average">Below Average</option>
                                <option value="Poor">Poor</option>
                            </select>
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

    <jsp:include page="footer.jsp" />
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.6.0/dist/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/toastr@2.1.4/build/toastr.min.js"></script>

    <script>
        // Reset form when modal is opened
        document.getElementById('newReceiptModal').addEventListener('show.bs.modal', function() {
            document.getElementById('receiptForm').reset();
        });

       $(document).on('click', '.edit-worker-btn', function() {
           const btn = $(this);

           // Get data from button attributes
           $('#editWorkerId').val(btn.data('id'));
           $('#editFirstName').val(btn.data('firstname'));
           $('#editLastName').val(btn.data('lastname'));
           $('#editEmail').val(btn.data('email'));
           $('#editDepartment').val(btn.data('department'));
           $('#editAge').val(btn.data('age'));
           $('#editHireDate').val(btn.data('hiredate')); // Add this line
           $('#editPerformance').val(btn.data('performance'));
           $('#editAddress').val(btn.data('address'));
           $('#editPhoneNumber').val(btn.data('phone'));
           $('#editSalary').val(btn.data('salary'));

           // Show the modal
           $('#editWorkerModal').modal('show');
       });

        // Delete button click handler
        $(document).on('click', '.delete-worker-btn', function() {
            const workerId = $(this).data('id');
            if (confirm("Are you sure you want to delete this worker?")) {
                const form = $('<form>')
                    .attr('method', 'post')
                    .attr('action', `${pageContext.request.contextPath}/workers/delete`)
                    .append($('<input>').attr('type', 'hidden').attr('name', 'workerId').val(workerId));

                form.appendTo('body').submit();
            }
        });
        function formatDateForInput(dateString) {
            if (!dateString) return '';
            const date = new Date(dateString);
            return date.toISOString().split('T')[0];
        }

        // Then modify your edit button handler to use this function
        $('#editHireDate').val(formatDateForInput(btn.data('hiredate')));
    </script>
</body>
</html>