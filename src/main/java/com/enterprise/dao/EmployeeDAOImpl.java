package com.enterprise.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.enterprise.model.Employee;

@Repository
@Transactional
public class EmployeeDAOImpl implements EmployeeDAO {

 @Autowired
 private SessionFactory sessionFactory;

 private Session getCurrentSession() {
     return sessionFactory.getCurrentSession();
 }

 @Override
 public List<Employee> findAll() {
  System.out.println("EmployeeDAOImpl.findAll called");
  List<Employee> list = getCurrentSession().createQuery("from Employee", Employee.class).getResultList();
  System.out.println("EmployeeDAOImpl.findAll returning count=" + (list == null ? 0 : list.size()));
  return list;
 }

 @Override
 public void save(Employee employee) {
  System.out.println("EmployeeDAOImpl.save called for: " + employee);
  getCurrentSession().saveOrUpdate(employee);
  // force Hibernate to execute SQL now (helpful for debugging)
  getCurrentSession().flush();
 }

}