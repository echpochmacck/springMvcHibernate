package com.maxim.spring.mvc_hibernate_aop.controller;

import com.maxim.spring.mvc_hibernate_aop.dao.EmployeeDAO;
import com.maxim.spring.mvc_hibernate_aop.dao.EmployeeDAOImpl;
import com.maxim.spring.mvc_hibernate_aop.entity.Employee;
import com.maxim.spring.mvc_hibernate_aop.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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

    @RequestMapping("/addNewEmployee")
    public String addNewEmployee(Model model) {
        Employee emp = new Employee();
        model.addAttribute("emp", emp);

        return "employeeInfo";
    }

    @RequestMapping("/saveEmployee")
    public String saveEmployee(@ModelAttribute("emp") Employee emp) {
        System.out.println(emp.toString());
        empService.saveEmployee(emp);
        return "redirect:/";
    }

    @RequestMapping("/updateInfo")
    public String updateEmployee(@RequestParam("empId") int id, Model model) {
        Employee emp = empService.getEmployee(id);
        model.addAttribute("emp", emp);
        return "employeeInfo";
    }

    @RequestMapping("/deleteEmployee")
    public String deleteEmployee(@RequestParam("empId") int id) {
        empService.deleteEmployee(id);
        return "redirect:/";
    }

}
