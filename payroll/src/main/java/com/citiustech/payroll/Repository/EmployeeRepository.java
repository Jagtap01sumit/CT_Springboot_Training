package com.citiustech.payroll.Repository;

import org.springframework.data.repository.CrudRepository;

import com.citiustech.payroll.model.Employee;

public interface EmployeeRepository extends CrudRepository<Employee, Integer> {

}
