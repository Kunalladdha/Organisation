package com.kunal.organisation.controller;

import com.kunal.organisation.dto.EmployeeDTO;
import com.kunal.organisation.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @GetMapping
    public String getText()
    {
        return "this is get api";
    }

    @PostMapping("/create")
    public EmployeeDTO createEmployee(@RequestBody EmployeeDTO employeeDTO)
    {
        return employeeService.saveEmployee(employeeDTO);
    }

}
