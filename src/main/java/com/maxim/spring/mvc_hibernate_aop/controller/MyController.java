package com.maxim.spring.mvc_hibernate_aop.controller;

import com.maxim.spring.mvc_hibernate_aop.dao.EmployeeDAO;
import com.maxim.spring.mvc_hibernate_aop.dao.EmployeeDAOImpl;
import com.maxim.spring.mvc_hibernate_aop.entity.Employee;
import com.maxim.spring.mvc_hibernate_aop.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class MyController {

    @Autowired
    private EmployeeService empService;
    @RequestMapping("/")
    public String showAllEmps(Model model) {
        List<Employee> emps = empService.getAllEmployees();
        model.addAttribute("allEmps", emps);
        return "allEmps";
    }
}
