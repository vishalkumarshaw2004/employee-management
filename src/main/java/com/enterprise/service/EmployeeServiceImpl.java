package com.enterprise.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.enterprise.dao.EmployeeDAO;
import com.enterprise.model.Employee;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

 @Autowired
 private EmployeeDAO employeeDAO;

 public void setEmployeeDAO(EmployeeDAO dao) {
  this.employeeDAO = dao;
 }

 @Override
 public List<Employee> getEmployees() {
  return employeeDAO.findAll();
 }

 @Override
 public void addEmployee(Employee employee) {
 
  System.out.println("EmployeeService.addEmployee called with: " + employee);
  if (employee == null) {
      throw new IllegalArgumentException("Employee must not be null");
  }
  if (employee.getName() == null || employee.getName().trim().isEmpty()) {
      throw new IllegalArgumentException("Employee name is required");
  }
  employeeDAO.save(employee);
 }

}