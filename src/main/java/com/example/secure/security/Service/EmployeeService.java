package com.example.secure.security.Service;

import com.example.secure.security.Entitites.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public Employee saveEmployee(Employee employee) {
        // Save employee to database using JdbcTemplate
        String sql = "INSERT INTO employees (name, age, salary, created_date) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, employee.getName(), employee.getAge(), employee.getSalary(), employee.getCreatedDate());
        return employee;
    }

    public List<Employee> getAllEmployees() {
        String sql = "SELECT id, name, age, salary, created_date AS createdDate FROM employees";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Employee.class));
    }

    public byte[] generateEmployeeReport() throws JRException, FileNotFoundException {
        List<Employee> employees = getAllEmployees();

        // Load Jasper report template
        InputStream reportStream = getClass().getResourceAsStream("/employees.jrxml");

        if (reportStream == null) {
            throw new FileNotFoundException("Jasper report template not found at /employees.jrxml");
        }

        try {

            // Convert employee data to Jasper data source
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(employees);

            // Compile the Jasper report from .jrxml to .jasper
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

            // Set parameters for the report if needed
            Map<String, Object> parameters = new HashMap<>();

            // Fill report
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);

            // Export report to PDF format
            return JasperExportManager.exportReportToPdf(jasperPrint);
        } catch (JRException e) {
            e.printStackTrace();
            throw new JRException("Error compiling or filling the Jasper report.", e);
        }
    }
}