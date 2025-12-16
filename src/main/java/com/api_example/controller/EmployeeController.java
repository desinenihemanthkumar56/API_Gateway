package com.api_example.controller;

import com.api_example.dto.APIResponse;
import com.api_example.dto.EmployeeDto;
import com.api_example.entity.Employee;
import com.api_example.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {
  private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    //http://localhost:8080/api/v1/employee/save
    @PostMapping("/save")
    public ResponseEntity<APIResponse<?>> saveEmployee(@Valid @RequestBody EmployeeDto employeeDto,
                                                            BindingResult result) {
       if(result.hasErrors()){
           Map<String, String> errors= new HashMap<>();
           List<FieldError>fieldErrors = result.getFieldErrors();

           for(FieldError e: fieldErrors){
               errors.put(e.getField(),e.getDefaultMessage());
           }
           APIResponse<Map<String, String >> response = new APIResponse<>();
           response.setMessage("Done");
           response.setData(errors);
           response.setStatus(500);
           return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
       }

        String returnValue = employeeService.saveEmployee(employeeDto);
        if (returnValue != null) {
            APIResponse<String> response = new APIResponse<>();
            response.setMessage("Done");
            response.setData("saved");
            response.setStatus(201);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } else {
            APIResponse<String> response = new APIResponse<>();
            response.setMessage("Done");
            response.setData("Duplicate Entry");
            response.setStatus(201);
            return new ResponseEntity<>(response, HttpStatus.CREATED);

        }
    }

    //http://localhost:8080/api/v1/employee/delete?id=
    @DeleteMapping("/delete")
    public ResponseEntity<APIResponse<String>>DeleteEmployee(
            @RequestParam long id
    ){
        employeeService.deleteEmployee(id);
        APIResponse<String> response =new APIResponse<>();
        response.setMessage("Done");
        response.setData("Delete");
        response.setStatus(200);
        return new ResponseEntity<>(response,HttpStatus.OK);

    }
    //http://localhost:8080/api/v1/employee/update?id=3
    @PutMapping("/update")
    public ResponseEntity<APIResponse<EmployeeDto>> updateEmployee(
            @RequestParam long id,
            @RequestBody EmployeeDto dto
    ){
        EmployeeDto employeeDto = employeeService.updateEmployee(id,dto);
        APIResponse<EmployeeDto> response =new APIResponse<>();
        response.setMessage("done");
        response.setData(employeeDto);
        response.setStatus(200);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
    //http://localhost:8080/api/v1/employee/all?pageNo=1&pageSize=6&description
   @GetMapping("/all")
   public ResponseEntity<APIResponse<List<Employee>>> getAllEmployees(
           @RequestParam(name="pageNo",required = false, defaultValue = "0")int pageNo,
           @RequestParam(name="pageSize",required = false,defaultValue = "3")int pageSize,
              @RequestParam(name="description",required = false,defaultValue = "name") String description,
           @RequestParam(name="dir",required = false,defaultValue = "asc")String dir
           ){
         List<Employee>employee = employeeService.getAllEmployees(pageNo,pageSize, description,dir);
       APIResponse<List<Employee>> response =new APIResponse<>();
       response.setMessage("done");
       response.setData(employee);
       response.setStatus(200);
       return new ResponseEntity<>(response,HttpStatus.OK);
   }

   //http://localhost:8080/api/v1/employee/getbyid?id=1
    @GetMapping("/getbyid")
    public ResponseEntity<APIResponse<Employee>> getEmployeeById(
            @RequestParam Long id
    ){
        Employee emp = employeeService.getEmployeeById(id);
        APIResponse<Employee> response= new APIResponse<>();
        response.setMessage("done");
        response.setData(emp);
        response.setStatus(200);
        return  new ResponseEntity<>(response,HttpStatus.OK);
    }


}

