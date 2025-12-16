package com.api_example.service;


import com.api_example.dto.EmployeeDto;
import com.api_example.entity.Employee;
import com.api_example.exceptions.ResourceNotFound;
import com.api_example.repository.EmployeeRepository;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    public String saveEmployee(EmployeeDto employeeDto){
        Employee e =new Employee();
        BeanUtils.copyProperties(employeeDto,e);
        try{
            employeeRepository.save(e);
        }catch(Exception ex){
            ex.printStackTrace();
            return null;
        }
         return "done";
        }

    public void deleteEmployee(long id) {
     employeeRepository.deleteById(id);
    }


    public EmployeeDto updateEmployee(long id, EmployeeDto dto) {
    Employee employee = employeeRepository.findById(id).get();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setMobile(dto.getMobile());
        Employee savedEmployee = employeeRepository.save(employee);

        EmployeeDto empDto =new EmployeeDto();
        BeanUtils.copyProperties(savedEmployee,empDto);
        return empDto;
    }

    public List<Employee> getAllEmployees(int pageNo, int pageSize, String description, String dir) {
       Sort sort = dir.equalsIgnoreCase("asc")?
               Sort.by(description).ascending(): Sort.by(description).descending();
        Pageable pageable=PageRequest.of(pageNo,pageSize, sort);
        Page<Employee> page = employeeRepository.findAll(pageable);
        List<Employee> employees = page.getContent();
        System.out.println(page.getNumber());
        System.out.println(page.getSize());
        System.out.println(page.getTotalPages());
        System.out.println(page.getTotalElements());
        System.out.println(pageable.getPageNumber());
        System.out.println(pageable.getPageSize());
        return employees;
    }

    public Employee getEmployeeById(Long id) {
       Employee employee =employeeRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFound ( "Record not found")
        );
        return employee;
    }


}
