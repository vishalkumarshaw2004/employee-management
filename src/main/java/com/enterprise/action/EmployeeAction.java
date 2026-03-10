package com.enterprise.action;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.enterprise.model.Employee;
import com.enterprise.service.EmployeeService;
import com.opensymphony.xwork2.ActionSupport;

@Component("employeeAction")
@Scope("prototype")
public class EmployeeAction extends ActionSupport {

    @Autowired
    private EmployeeService employeeService;

    private List<Employee> employees;
    private Employee employee;

    public String execute() {
        employees = employeeService.getEmployees();
        return SUCCESS;
    }

    public String add() {
        employeeService.addEmployee(employee);
        return SUCCESS;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}