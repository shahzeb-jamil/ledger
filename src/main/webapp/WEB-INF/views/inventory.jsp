<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inventory Management</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/toastr@2.1.4/build/toastr.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <jsp:include page="header.jsp" />
    <div class="container-fluid">
        <h1 class="text-center my-4">Accessories</h1>

        <div class="row mb-4">
            <div class="col-md-6 offset-md-3">
                <form action="${pageContext.request.contextPath}/inventory/search" method="get" class="d-flex">
                    <input type="text" name="itemName" class="form-control me-2" placeholder="Search by item name"
                           value="${searchTerm}">
                    <button type="submit" class="btn btn-primary">Search</button>
                </form>
            </div>
        </div>

        <div class="row mb-4">
            <div class="col-12 text-end">
                <button type="button" class="btn btn-success" data-bs-toggle="modal" data-bs-target="#newItemModal">
                    Add New Item
                </button>
            </div>
        </div>

        <div class="table-responsive">
            <table class="table table-striped table-hover table-bordered">
                <thead>
                    <tr>
                        <th>Item Name</th>
                        <th>Unit Price</th>
                        <th>Quantity</th>
                        <th>Customer</th>
                        <th>Last Updated</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="item" items="${items}">
                        <tr>
                            <td>
                                <div>${item.itemName}</div>
                                <small class="text-muted">${item.description}</small>
                            </td>
                            <td>
                                <fmt:formatNumber value="${item.unitPrice}" type="currency" currencySymbol="PKR "/>
                            </td>
                            <td>${item.quantity}</td>
                            <td>${item.customerName}</td>
                            <td>
                                <fmt:formatDate value="${item.date}" pattern="yyyy-MM-dd HH:mm"/>
                            </td>
                            <td>
                                <div class="btn-group">
                                    <button type="button" class="btn btn-sm btn-primary edit-item-btn"
                                            data-id="${item.id}"
                                            data-name="${item.itemName}"
                                            data-description="${item.description}"
                                            data-price="${item.unitPrice}"
                                            data-quantity="${item.quantity}"
                                            data-customer="${item.customerName}">
                                        Edit
                                    </button>
                                    <button type="button" class="btn btn-sm btn-danger delete-item-btn"
                                            data-id="${item.id}">
                                        Delete
                                    </button>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Add New Item Modal -->
    <div class="modal fade" id="newItemModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">Add New Item</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <form action="${pageContext.request.contextPath}/inventory/new" method="post">
                    <div class="modal-body">
                        <div class="mb-3">
                            <label class="form-label">Item Name</label>
                            <input type="text" name="itemName" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Description</label>
                            <textarea name="description" class="form-control"></textarea>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Unit Price</label>
                            <input type="number" name="unitPrice" class="form-control" step="0.01" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Quantity</label>
                            <input type="number" name="quantity" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Customer Name</label>
                            <input type="text" name="customerName" class="form-control" required>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                        <button type="submit" class="btn btn-primary">Save Item</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <!-- Edit Item Modal -->
    <div class="modal fade" id="editItemModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">Edit Item</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <form action="${pageContext.request.contextPath}/inventory/update" method="post">
                    <input type="hidden" id="editItemId" name="id">
                    <div class="modal-body">
                        <div class="mb-3">
                            <label class="form-label">Item Name</label>
                            <input type="text" id="editItemName" name="itemName" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Description</label>
                            <textarea id="editDescription" name="description" class="form-control"></textarea>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Unit Price</label>
                            <input type="number" id="editUnitPrice" name="unitPrice" class="form-control" step="0.01" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Quantity</label>
                            <input type="number" id="editQuantity" name="quantity" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Customer Name</label>
                            <input type="text" id="editCustomerName" name="customerName" class="form-control" required>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                        <button type="submit" class="btn btn-primary">Update Item</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <jsp:include page="footer.jsp" />

    <!-- Scripts -->
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.6.0/dist/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/toastr@2.1.4/build/toastr.min.js"></script>

    <script>
    $(document).ready(function() {
        // Edit button click handler
        $(document).on('click', '.edit-item-btn', function() {
            const btn = $(this);

            // Get data from button attributes
            $('#editItemId').val(btn.data('id'));
            $('#editItemName').val(btn.data('name'));
            $('#editDescription').val(btn.data('description'));
            $('#editUnitPrice').val(btn.data('price'));
            $('#editQuantity').val(btn.data('quantity'));
            $('#editCustomerName').val(btn.data('customer'));

            // Show the modal
            $('#editItemModal').modal('show');
        });

        // Delete button click handler
        $(document).on('click', '.delete-item-btn', function() {
            const itemId = $(this).data('id');
            if (confirm("Are you sure you want to delete this item?")) {
                const form = $('<form>')
                    .attr('method', 'post')
                    .attr('action', `${pageContext.request.contextPath}/inventory/delete`)
                    .append($('<input>').attr('type', 'hidden').attr('name', 'itemId').val(itemId));

                form.appendTo('body').submit();
            }
        });
    });
    </script>
</body>
</html>