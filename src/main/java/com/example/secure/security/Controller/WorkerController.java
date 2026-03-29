package com.example.secure.security.Controller;

import com.example.secure.security.Entitites.Expense;
import com.example.secure.security.Entitites.Worker;
import com.example.secure.security.Service.WorkerService;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/workers")
public class WorkerController {

    private static final int MAX_PAGE_SIZE = 1000;
    private static final String DEFAULT_PAGE_SIZE = "50";

    @Autowired
    private WorkerService workerService;

    @PostMapping("/upload")
    public String uploadWorkers(@RequestParam("file") MultipartFile file, Model model) {
        try {
            List<Worker> workers = workerService.saveWorkersFromCsv(file);
            model.addAttribute("workers", workers);
            return "workers";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to upload the CSV file: " + e.getMessage());
            return "error";
        }
    }
    @GetMapping
    public String getAllWorkers(Model model) {
        return "redirect:/workers/search?size=100";

    }

//    @GetMapping
//    public String getAllWorkers(Model model) {
//        List<Worker> workers = workerService.getAllWorkers();
//        model.addAttribute("workers", workers);
//        return "workers";
//    }

//    @GetMapping("/page")
//    public String getWorkers(
//            @RequestParam(value = "page", defaultValue = "0") int page,  // Default to page 0
//            @RequestParam(value = "size", defaultValue = "10") int size, // Default to 10 items per page
//            Model model) {
//
//        // Fetch paginated list of workers
//        List<Worker> workers = workerService.getWorkers(page, size);
//
//        // Calculate total pages for pagination (adjust logic if needed)
//        long totalRecords = workerService.getTotalWorkerCount();
//        int totalPages = (int) Math.ceil((double) totalRecords / size);
//
//        // Add attributes to the model
//        model.addAttribute("workers", workers);
//        model.addAttribute("currentPage", page);
//        model.addAttribute("pageSize", size);
//        model.addAttribute("totalPages", totalPages);
//
//        return "workers"; // Name of the JSP file (without `.jsp`)
//    }

    @GetMapping("/download/pdf")
    public void downloadPdf(HttpServletResponse response) throws IOException {
        // Set response headers for PDF download
        response.setContentType(MediaType.APPLICATION_PDF_VALUE);
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=workers_list.pdf");

        try (ServletOutputStream outputStream = response.getOutputStream()) {
            // Initialize PDF document and writer
            PdfDocument pdf = new PdfDocument(new PdfWriter(outputStream));
            Document document = new Document(pdf, PageSize.A4.rotate());
            document.setMargins(20, 20, 20, 20);

            // Fetch total records and batch size
            int batchSize = 1000; // Number of records per batch
            int totalRecords = (int) workerService.getTotalWorkerCount();
            int totalPages = totalRecords / batchSize;

            // Process data in batches
            for (int page = 0; page < totalPages; page++) {
                // Fetch a batch of workers
                List<Worker> workersBatch = workerService.getWorkers(page, batchSize);

                // Add batch-specific title
                document.add(new Paragraph("Workers List - Batch " + (page + 1))
                        .setFontSize(18)
                        .setFontColor(new DeviceRgb(0, 0, 255))
                        .setTextAlignment(TextAlignment.CENTER));

                // Generate table for the batch
                Table table = workerService.generateWorkerTable(workersBatch);
                document.add(table);
            }

            // Close the document
            document.close();
        } catch (IOException e) {
            // Handle streaming errors
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            e.printStackTrace();
        }
    }

    @GetMapping("/download/csv")
    public void downloadCsv(HttpServletResponse response) throws IOException {
        // Set response headers for CSV download
        response.setContentType("text/csv");
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=workers_list.csv");

        try (ServletOutputStream outputStream = response.getOutputStream()) {
            // Fetch all workers
            List<Worker> workers = workerService.getAllWorkers();

            // Generate CSV data
            byte[] csvData = workerService.convertToCSV(workers);

            // Write CSV data to the response output stream
            outputStream.write(csvData);
            outputStream.flush();
        } catch (IOException e) {
            // Handle streaming errors
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            e.printStackTrace();
        }
    }

    @GetMapping("/search")
    public String searchWorkers(
            @RequestParam(value = "query", required = false, defaultValue = "") String query,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "100") int size,
            Model model) {

        List<String> departments = workerService.getDepartmentsList();
        // Trim and validate query
        query = query.trim();

        List<Worker> allMatchingWorkers = workerService.searchWorkers(query);
        int totalMatchingWorkers = allMatchingWorkers.size();
        int totalPages = (int) Math.ceil((double) totalMatchingWorkers / size);

        // Ensure page is within valid range
        page = Math.max(0, Math.min(page, totalPages - 1));

        int start = page * size;
        int end = Math.min(start + size, totalMatchingWorkers);

        List<Worker> workersForPage = allMatchingWorkers.subList(start, end);

        model.addAttribute("workers", workersForPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("searchQuery", query);
        model.addAttribute("noResults", allMatchingWorkers.isEmpty());
        model.addAttribute("totalRecords", totalMatchingWorkers);
        model.addAttribute("departments", departments);

        return "workers";
    }

    @PostMapping("/new")
    public String createWorker(@ModelAttribute Worker worker) {
        workerService.createWorker(worker);
        return "redirect:/workers/search?size=100";
    }


    @PostMapping("/update")
    public String updateWorker(@ModelAttribute Worker worker) {
        workerService.updateWorker(worker);
        return "redirect:/workers/search?size=100";
    }

    @PostMapping("/delete")
    public String deleteWorker(@RequestParam String workerId) {
        workerService.deleteWorker(workerId);
        return "redirect:/workers/search?size=100";
    }
}