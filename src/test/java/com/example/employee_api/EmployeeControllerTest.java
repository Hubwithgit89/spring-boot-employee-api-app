package com.example.employee_api;

import com.example.employee_api.controller.EmployeeController;
import com.example.employee_api.model.Employee;
import com.example.employee_api.service.EmployeeService;
import jakarta.servlet.ServletContext;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.util.Assert;

import java.util.ArrayList;
import java.util.List;

@WebMvcTest
public class EmployeeControllerTest {

    @MockBean
    private EmployeeService employeeService;

    @Autowired
    private MockMvc mockMvc;

    @InjectMocks
    private EmployeeController employeeController;

    String baseURL ="";

    @Test
    public  void saveEmployeesTest(){
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee(1,"emp1", "dev1"));
        employeeList.add(new Employee(2,"emp2", "lead"));
        employeeList.add(new Employee(3,"emp3", "manager"));

        System.out.println("UNIT test");

        Assert.hasText("SS","SS");


    }


}
