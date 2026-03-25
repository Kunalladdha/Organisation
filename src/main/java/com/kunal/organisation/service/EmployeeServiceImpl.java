package com.kunal.organisation.service;

import com.kunal.organisation.dto.EmployeeDTO;
import com.kunal.organisation.entity.Employee;
import com.kunal.organisation.repository.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService  {


    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDTO saveEmployee(EmployeeDTO employeeDTO) {

        Employee emp = modelMapper.map(employeeDTO,Employee.class);
        Employee saved=employeeRepository.save(emp);
        return modelMapper.map(saved,EmployeeDTO.class);
    }
}
