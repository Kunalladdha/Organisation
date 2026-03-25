package com.kunal.organisation.service;

import com.kunal.organisation.dto.EmployeeDTO;
import com.kunal.organisation.entity.Employee;

public interface EmployeeService {

    EmployeeDTO saveEmployee(EmployeeDTO employeeDTO);

}
