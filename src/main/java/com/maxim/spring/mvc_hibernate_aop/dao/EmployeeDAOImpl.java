package com.maxim.spring.mvc_hibernate_aop.dao;
import com.maxim.spring.mvc_hibernate_aop.entity.Employee;
import jakarta.transaction.Transactional;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class EmployeeDAOImpl implements EmployeeDAO {
    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<Employee> getAllEmployees() {
        Session session = sessionFactory.getCurrentSession();
//        List<Employee> emps = session
//                .createQuery("from Employee", Employee.class)
//                .getResultList();
        Query<Employee> query =session.createQuery("from Employee", Employee.class);
        List<Employee> emps = query.getResultList();
        return emps;
    }

    @Override
    public void saveEmployee(Employee emp) {
        Session session = sessionFactory.getCurrentSession();
        System.out.println(emp.getId());
        if(emp.getId() == 0) {
            session.persist(emp);
        }else {
            session.merge(emp);
        }
    }

    @Override
    public Employee getEmployee(int id) {
        Session session = sessionFactory.getCurrentSession();
        Employee emp = session.find(Employee.class, id);
        return emp;
    }

    @Override
    public void deleteEmployee(int id) {
        Session session = sessionFactory.getCurrentSession();
        Employee emp = session.find(Employee.class, id);
        session.remove(emp);
    }
}
