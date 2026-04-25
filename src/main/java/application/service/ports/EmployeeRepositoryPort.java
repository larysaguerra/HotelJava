package application.service.ports;

import application.domain.Employee;
import application.domain.Guest;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepositoryPort {

    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Optional<Employee> findEmployeeById(int id);
    Employee updateEmployee(int id, Employee employee);
    void deleteEmployeeById(int id);

}