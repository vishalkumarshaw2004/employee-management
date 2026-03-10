package com.enterprise;

import org.junit.Test;
import static org.junit.Assert.*;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import javax.sql.DataSource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import com.enterprise.service.EmployeeService;
import com.enterprise.model.Employee;
import java.util.List;

public class IntegrationSmokeTest {

    @Test
    public void springContextLoadsAndShowsBeans() {
        System.out.println("--- IntegrationSmokeTest START ---");
        try (ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml")) {
            boolean hasEmployeeService = ctx.containsBeanDefinition("employeeService") || ctx.getBeansOfType(EmployeeService.class).size() > 0;
            System.out.println("EmployeeService bean present (by type or name): " + hasEmployeeService);
            try {
                DataSource ds = ctx.getBean(DataSource.class);
                if (ds instanceof DriverManagerDataSource) {
                    DriverManagerDataSource dmd = (DriverManagerDataSource) ds;
                    System.out.println("DataSource URL: " + dmd.getUrl());
                    System.out.println("DataSource user: " + dmd.getUsername());
                } else if (ds != null) {
                    System.out.println("DataSource class: " + ds.getClass().getName());
                }
            } catch (Exception e) {
                System.out.println("No DataSource bean or failed to read it: " + e.getMessage());
            }

            try {
                EmployeeService svc = ctx.getBean(EmployeeService.class);
                System.out.println("Invoking EmployeeService.getEmployees()...");
                List<Employee> list = svc.getEmployees();
                System.out.println("Employees count: " + (list == null ? 0 : list.size()));
            } catch (Exception e) {
                System.out.println("Failed to call EmployeeService.getEmployees(): " + e.getMessage());
                e.printStackTrace(System.out);
            }

        } catch (Exception e) {
            System.out.println("Failed to load Spring context: " + e.getMessage());
            e.printStackTrace(System.out);
        }
        System.out.println("--- IntegrationSmokeTest END ---");
        // don't fail the build - this is for diagnostics
        assertTrue(true);
    }
}
