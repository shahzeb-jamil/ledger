<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ledger Report</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/toastr@2.1.4/build/toastr.min.css" rel="stylesheet">
    <style>
        .balance-positive {
            color: green;
        }
        .balance-negative {
            color: red;
        }
        @media print {
            .no-print {
                display: none;
            }
            .print-only {
                display: block;
            }
        }
    </style>
</head>
<body class="bg-light">
    <jsp:include page="header.jsp" />
    <div class="container-fluid">
        <h1 class="text-center my-4">Ledger Report</h1>

        <div class="row mb-4">
            <div class="col-md-3">
                <form id="filterForm" class="d-flex flex-column">
                    <div class="mb-3">
                        <label class="form-label">Filter by Month</label>
                        <select id="monthFilter" class="form-select">
                            <option value="">All Months</option>
                            <option value="0">January</option>
                            <option value="1">February</option>
                            <option value="2">March</option>
                            <option value="3">April</option>
                            <option value="4">May</option>
                            <option value="5">June</option>
                            <option value="6">July</option>
                            <option value="7">August</option>
                            <option value="8">September</option>
                            <option value="9">October</option>
                            <option value="10">November</option>
                            <option value="11">December</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Filter by Year</label>
                        <select id="yearFilter" class="form-select">
                            <option value="">All Years</option>
                            <option value="2023">2023</option>
                            <option value="2024">2024</option>
                            <option value="2025">2025</option>
                        </select>
                    </div>
                    <button type="button" id="applyFilter" class="btn btn-primary">Apply Filter</button>
                </form>
            </div>
            <div class="col-md-9 text-end">
                <button id="printLedger" class="btn btn-info me-2">Print</button>
                <button id="downloadPdf" class="btn btn-success">Download PDF</button>
            </div>
        </div>

        <div class="table-responsive">
            <table id="ledgerTable" class="table table-striped table-hover table-bordered">
                <thead>
                    <tr>
                        <th>Date</th>
                        <th>Name</th>
                        <th>Description</th>
                        <th>Debit (PKR)</th>
                        <th>Credit (PKR)</th>
                        <th>Balance (PKR)</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="entry" items="${ledgerEntries}">
                        <tr data-month="${entry.month}" data-year="${entry.year}">
                            <td>
                                <fmt:formatDate value="${entry.date}" pattern="yyyy-MM-dd"/>
                            </td>
                            <td>${entry.name}</td>
                            <td>${entry.description}</td>
                            <td class="text-end">
                                <c:if test="${entry.debit > 0}">
                                    <fmt:formatNumber value="${entry.debit}" type="currency" currencySymbol=""/>
                                </c:if>
                            </td>
                            <td class="text-end">
                                <c:if test="${entry.credit > 0}">
                                    <fmt:formatNumber value="${entry.credit}" type="currency" currencySymbol=""/>
                                </c:if>
                            </td>
                            <td class="text-end ${entry.balance >= 0 ? 'balance-positive' : 'balance-negative'}">
                                <fmt:formatNumber value="${entry.balance}" type="currency" currencySymbol=""/>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
                <tfoot>
                    <tr class="table-dark">
                        <td colspan="3" class="text-end"><strong>Totals:</strong></td>
                        <td class="text-end"><strong id="totalDebit"></strong></td>
                        <td class="text-end"><strong id="totalCredit"></strong></td>
                        <td class="text-end"><strong id="finalBalance"></strong></td>
                    </tr>
                </tfoot>
            </table>
        </div>
    </div>

    <jsp:include page="footer.jsp" />

    <!-- Scripts -->
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.6.0/dist/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/toastr@2.1.4/build/toastr.min.js"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/jspdf/2.5.1/jspdf.umd.min.js"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/jspdf-autotable/3.5.28/jspdf.plugin.autotable.min.js"></script>

    <script>
    $(document).ready(function() {
        // Set current month as default selected option
        const currentDate = new Date();
        $("#monthFilter").val(currentDate.getMonth());
        $("#yearFilter").val(currentDate.getFullYear());

        // Apply filter function
        $("#applyFilter").on("click", function() {
            filterTable();
            calculateTotals();
        });

        // Initial filter and total calculation
        filterTable();
        calculateTotals();

        // Print functionality
        $("#printLedger").on("click", function() {
            window.print();
        });

        // Download PDF functionality
        $("#downloadPdf").on("click", function() {
            generatePDF();
        });

        // Function to filter table based on month and year
        function filterTable() {
            const selectedMonth = $("#monthFilter").val();
            const selectedYear = $("#yearFilter").val();

            $("#ledgerTable tbody tr").each(function() {
                const rowMonth = $(this).data("month");
                const rowYear = $(this).data("year");

                let showRow = true;

                if (selectedMonth !== "" && rowMonth !== parseInt(selectedMonth)) {
                    showRow = false;
                }

                if (selectedYear !== "" && rowYear !== parseInt(selectedYear)) {
                    showRow = false;
                }

                $(this).toggle(showRow);
            });
        }

        // Function to calculate totals
        function calculateTotals() {
            let totalDebit = 0;
            let totalCredit = 0;

            $("#ledgerTable tbody tr:visible").each(function() {
                const debitText = $(this).find("td:eq(3)").text().trim();
                const creditText = $(this).find("td:eq(4)").text().trim();

                if (debitText) {
                    totalDebit += parseFloat(debitText.replace(/,/g, ""));
                }

                if (creditText) {
                    totalCredit += parseFloat(creditText.replace(/,/g, ""));
                }
            });

            const finalBalance = totalCredit - totalDebit;

            $("#totalDebit").text(formatCurrency(totalDebit));
            $("#totalCredit").text(formatCurrency(totalCredit));
            $("#finalBalance").text(formatCurrency(finalBalance));

            // Set color for final balance
            if (finalBalance >= 0) {
                $("#finalBalance").removeClass("balance-negative").addClass("balance-positive");
            } else {
                $("#finalBalance").removeClass("balance-positive").addClass("balance-negative");
            }
        }

        // Function to format currency
        function formatCurrency(amount) {
            return new Intl.NumberFormat('en-PK', {
                minimumFractionDigits: 2,
                maximumFractionDigits: 2
            }).format(amount);
        }

        // Function to generate PDF
        function generatePDF() {
            const { jsPDF } = window.jspdf;
            const doc = new jsPDF();

            // Add title
            doc.setFontSize(18);
            console.log(typeof doc);
            doc.text("Simpaisa", 14, 22);

            // Add filter information
            doc.setFontSize(12);
            const monthNames = ["January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"];
            const filterMonth = $("#monthFilter").val() !== "" ? monthNames[parseInt($("#monthFilter").val())] : "All";
            const filterYear = $("#yearFilter").val() !== "" ? $("#yearFilter").val() : "All";


         const today = new Date();
         const formattedDate = today.getDate().toString().padStart(2, '0') + "-" +
                               (today.getMonth() + 1).toString().padStart(2, '0') + "-" +
                               today.getFullYear().toString().slice(-2);

         doc.text("Generated on: " + formattedDate, 14, 38);


            // Create table
            const tableColumn = ["Date", "Name", "Description", "Debit (PKR)", "Credit (PKR)", "Balance (PKR)"];
            const tableRows = [];

            $("#ledgerTable tbody tr:visible").each(function() {
                const rowData = [];
                $(this).find("td").each(function(index) {
                    if (index < 6) {  // Only include the first 6 columns
                        rowData.push($(this).text().trim());
                    }
                });
                tableRows.push(rowData);
            });

            // Add totals row
            tableRows.push([
                "", "", "Totals:",
                $("#totalDebit").text(),
                $("#totalCredit").text(),
                $("#finalBalance").text()
            ]);

            // Generate table
            doc.autoTable({
                head: [tableColumn],
                body: tableRows,
                startY: 45,
                theme: 'grid',
                styles: {
                    fontSize: 10,
                    cellPadding: 3,
                    overflow: 'linebreak',
                    halign: 'left',
                    valign: 'middle'
                },
                columnStyles: {
                    3: { halign: 'right' },  // Debit column
                    4: { halign: 'right' },  // Credit column
                    5: { halign: 'right' }   // Balance column
                },
                didParseCell: function(data) {
                    // Add color to balance column
                    if (data.column.index === 5 && data.section === 'body') {
                        const balanceValue = parseFloat(data.cell.raw.replace(/,/g, ""));
                        if (!isNaN(balanceValue)) {
                            data.cell.styles.textColor = balanceValue >= 0 ? [0, 128, 0] : [255, 0, 0];
                        }
                    }
                }
            });

            // Add footer
            const pageCount = doc.internal.getNumberOfPages();
            for (let i = 1; i <= pageCount; i++) {
                doc.setPage(i);
                doc.setFontSize(10);
                doc.text(`Page ${i} of ${pageCount}`, doc.internal.pageSize.width / 2, doc.internal.pageSize.height - 10, { align: 'center' });
                doc.text("Simpaisa © 2025. All rights reserved.", 14, doc.internal.pageSize.height - 10);
            }

            // Save the PDF
            doc.save("Ledger_Report.pdf");
        }
    });
    </script>
</body>
</html>