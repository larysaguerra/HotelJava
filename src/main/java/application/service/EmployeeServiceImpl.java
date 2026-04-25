package application.service;

import application.domain.Employee;
import application.repository.EmployeeRepository;
import application.service.outputs.EmployeeService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class EmployeeServiceImpl implements EmployeeService {

    Scanner sc = new Scanner(System.in);

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee createEmployee(int id, String name, String lastName, String email, String password, Boolean state, String position, double salary) {
        if (employeeRepository.findEmployeeById(id).isPresent()) {
            throw new IllegalArgumentException("Ya existe un empleado con id: " + id);
        }

        Employee employee = new Employee(id, name, lastName, email, password, state, position, salary);
        employeeRepository.saveEmployee(employee);
        return employee;
    }

    @Override
    public Employee updateEmployee(int id, String name, String lastName, String email, String password, Boolean state, String position, double salary) {
        Employee employee = employeeRepository.findEmployeeById(id)
                .orElseThrow(() -> new IllegalArgumentException("Empleado no encontrado con id: " + id));

        employee.setName(name);
        employee.setLastName(lastName);
        employee.setEmail(email);
        employee.setPassword(password);
        employee.setState(state);
        employee.setPosition(position);
        employee.setSalary(salary);

        employeeRepository.updateEmployee(employee.getId(), employee);
        return employee;
    }

    @Override
    public Optional<Employee> getEmployeeById(int id) {
        return employeeRepository.findEmployeeById(id);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.getAllEmployees();
    }

    @Override
    public void deleteEmployeeById(int id) {
        employeeRepository.deleteEmployeeById(id);
    }
}
