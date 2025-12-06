package com.example.employee_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


//Create two APIS
//
//First API has to receive the list of Employee Objects which contains ID, NAME, RANK,
// store this list of objects in collections without duplicate employee object
//
//Second API pass two arguments first argument should be a string, values can be either ASC, DESC.
// Second argument is also a string
//which value can be either ID or NAME or RANK defined in employee object.
// Based on these two value it has to do sorting of the object stored in collection in First API.


@SpringBootApplication
public class EmployeeApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeApiApplication.class, args);


	}



}
