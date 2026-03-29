package com.example.secure.security.Service;

import com.example.secure.security.Entitites.Expense;
import com.example.secure.security.Entitites.Worker;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import jakarta.servlet.ServletOutputStream;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class WorkerService {

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<Worker> saveWorkersFromCsv(MultipartFile file) throws Exception {
        List<Worker> workers = new ArrayList<>();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8));
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader())) {

            List<String> expectedHeaders = List.of("FirstName", "LastName", "Email", "Department", "Age", "HireDate",
                    "Performance", "Address", "PhoneNumber", "Salary");
            if (!csvParser.getHeaderMap().keySet().containsAll(expectedHeaders)) {
                throw new IllegalArgumentException("CSV headers must include all required fields.");
            }

//            for (CSVRecord record : csvParser) {
//                try {
//                    Worker worker = new Worker(
//                            null,
//                            record.get("FirstName"),
//                            record.get("LastName"),
//                            record.get("Email"),
//                            record.get("Department"),
//                            Integer.parseInt(record.get("Age")),
//                            dateFormat.parse(record.get("HireDate")),
//                            record.get("Performance"),
//                            record.get("Address"),
//                            record.get("PhoneNumber"),
//                            Double.parseDouble(record.get("Salary"))
//                    );
//                    workers.add(worker);
//                } catch (Exception e) {
//                    throw new IllegalArgumentException("Error in CSV data format: " + e.getMessage());
//                }
//            }
        }

        mongoTemplate.insertAll(workers);
        return workers;
    }

    public long getTotalWorkerCount() {
        return mongoTemplate.count(new Query(), "workers");
    }

    public List<Worker> getWorkers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Query query = new Query().with(pageable);
        return mongoTemplate.find(query, Worker.class);
    }

    public List<Worker> getAllWorkers() {
        return mongoTemplate.findAll(Worker.class);
    }

    public byte[] convertToCSV(List<Worker> workers) {
        StringBuilder csv = new StringBuilder();

        // Headers
        csv.append("Name,Email,Department,Age,Hire Date,Performance,Address,Phone,Salary\n");

        // Data rows
        for (Worker worker : workers) {
            csv.append(String.format("%s %s,", worker.getFirstName(), worker.getLastName()))
                    .append(worker.getEmail()).append(",")
                    .append(worker.getDepartment()).append(",")
                    .append(worker.getAge()).append(",")
                    .append(worker.getHireDate()).append(",")
                    .append(worker.getPerformance()).append(",")
                    .append(worker.getAddress().replace(",", " ")).append(",")  // Remove commas from address
                    .append(worker.getPhoneNumber()).append(",")
                    .append(worker.getSalary()).append("\n");
        }

        return csv.toString().getBytes(StandardCharsets.UTF_8);
    }

    public Table generateWorkerTable(List<Worker> workers) {
        float[] columnWidths = {2f, 3f, 2f, 3f, 2f, 3f, 2f, 2f, 2f};
        Table table = new Table(columnWidths);
        table.setWidth(100);

        // Add table headers
        table.addCell(new Cell().add(new Paragraph("Name").setTextAlignment(TextAlignment.CENTER)));
        table.addCell(new Cell().add(new Paragraph("Email").setTextAlignment(TextAlignment.CENTER)));
        table.addCell(new Cell().add(new Paragraph("Department").setTextAlignment(TextAlignment.CENTER)));
        table.addCell(new Cell().add(new Paragraph("Age").setTextAlignment(TextAlignment.CENTER)));
        table.addCell(new Cell().add(new Paragraph("Hire Date").setTextAlignment(TextAlignment.CENTER)));
        table.addCell(new Cell().add(new Paragraph("Performance").setTextAlignment(TextAlignment.CENTER)));
        table.addCell(new Cell().add(new Paragraph("Address").setTextAlignment(TextAlignment.CENTER)));
        table.addCell(new Cell().add(new Paragraph("Phone").setTextAlignment(TextAlignment.CENTER)));
        table.addCell(new Cell().add(new Paragraph("Salary").setTextAlignment(TextAlignment.CENTER)));

        // Add data rows
        for (Worker worker : workers) {
            table.addCell(new Cell().add(new Paragraph(worker.getFirstName() + " " + worker.getLastName())));
            table.addCell(new Cell().add(new Paragraph(worker.getEmail())));
            table.addCell(new Cell().add(new Paragraph(worker.getDepartment())));
            table.addCell(new Cell().add(new Paragraph(String.valueOf(worker.getAge()))));
            table.addCell(new Cell().add(new Paragraph(worker.getHireDate().toString())));
            table.addCell(new Cell().add(new Paragraph(worker.getPerformance())));
            table.addCell(new Cell().add(new Paragraph(worker.getAddress())));
            table.addCell(new Cell().add(new Paragraph(worker.getPhoneNumber())));
            table.addCell(new Cell().add(new Paragraph(String.valueOf(worker.getSalary()))));
        }

        return table;
    }
    public List<Worker> searchWorkers(String query) {
        if (query == null || query.trim().isEmpty()) {
            return mongoTemplate.findAll(Worker.class);
        }

        // Use exact match criteria instead of regex
        Criteria criteria = Criteria.where("email").is(query);
        Query searchQuery = new Query(criteria);

        return mongoTemplate.find(searchQuery, Worker.class);
    }

    public List<Worker> getWorkersByDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            return getAllWorkers();
        }

        // Create query to find workers in the specified department
        Query query = new Query(Criteria.where("department").is(department));
        return mongoTemplate.find(query, Worker.class);
    }
    public List<String> getDepartmentsList() {
        // Get distinct departments from workers collection
        Query query = new Query();
        query.fields().include("department");
        List<Worker> workers = mongoTemplate.find(query, Worker.class);

        // Extract unique departments and sort them
        return workers.stream()
                .map(Worker::getDepartment)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    public Worker createWorker( Worker worker) {
        return mongoTemplate.save(worker);
    }



    public void updateWorker( Worker worker) {
         mongoTemplate.save(worker);
    }

    public void deleteWorker(@RequestParam String workerId) {
        Query query = new Query(Criteria.where("id").is(workerId));
        mongoTemplate.remove(query, Worker.class);
    }
}
