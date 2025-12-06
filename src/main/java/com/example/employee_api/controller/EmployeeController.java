package com.example.employee_api.controller;


import com.example.employee_api.model.Employee;
import com.example.employee_api.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {


    @Autowired
    private EmployeeService employeeService;


    @PostMapping()
    public ResponseEntity<?>  saveEmployees(@RequestBody List<Employee> employeesList){

        employeeService.saveEmployees(employeesList);


        return ResponseEntity.created(URI.create("Employyes")).build();
    }


    @GetMapping()
    public  ResponseEntity<List<Employee>>  getEmployee(@RequestParam(name = "dir") String dir,
                                                        @RequestParam(name = "column") String column ){

        List<Employee> employeesList = employeeService.getSortedEmployee(dir,column);

        return new ResponseEntity<>(employeesList, HttpStatus.OK);

    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Kubernetes CI/CD!";
    }


}
