package com.example.employee_api.service;

import com.example.employee_api.model.Employee;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private static Set<Employee> EMPLOYEE_SET = new HashSet<>();

    public void saveEmployees(List<Employee> employeesList) {


       EMPLOYEE_SET.addAll(employeesList);


    }


    public List<Employee> getSortedEmployee(String dir, String column) {

        switch (column){
            case "id":
                if("ASC".equals(dir)){
                   return  EMPLOYEE_SET.stream().sorted(Comparator.comparing(Employee::getId)).collect(Collectors.toList());
                }else{
                    return  EMPLOYEE_SET.stream().sorted(Comparator.comparing(Employee::getId).reversed()).collect(Collectors.toList());
                }

            case "name":
                if("ASC".equals(dir)){
                    return  EMPLOYEE_SET.stream().sorted(Comparator.comparing(Employee::getName)).collect(Collectors.toList());
                }else{
                    return  EMPLOYEE_SET.stream().sorted(Comparator.comparing(Employee::getName).reversed()).collect(Collectors.toList());
                }
            case "rank":
                if("ASC".equals(dir)){
                    return  EMPLOYEE_SET.stream().sorted(Comparator.comparing(Employee::getRank)).collect(Collectors.toList());
                }else{
                    return  EMPLOYEE_SET.stream().sorted(Comparator.comparing(Employee::getRank).reversed()).collect(Collectors.toList());
                }
        }
        return  new ArrayList<>();

    }
}
