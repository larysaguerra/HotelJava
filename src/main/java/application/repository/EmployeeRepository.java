package application.repository;

import application.domain.Employee;
import application.service.ports.EmployeeRepositoryPort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class EmployeeRepository implements EmployeeRepositoryPort {

    List<Employee> employees = new ArrayList<>(
            Arrays.asList(
                    new Employee(1, "Larysa","Guerra", "larysaguerra@corre.com", "12345", true, "Gerente", 2000.0),
                    new Employee(2, "Juan","Perez", "juanperez@corre.com", "12345", true, "Conserje", 1000.0),
                    new Employee(3, "Andrea","Navarro", "andreanavarro@corre.com", "12345", true, "Administrador", 1500.0)
            )
    );

    // save
    @Override
    public Employee saveEmployee(Employee employee){
        employees.add(employee);
        return employee;
    }

    // findAll
    @Override
    public List<Employee> getAllEmployees(){
        return employees;
    }

    // findById
    @Override
    public Optional<Employee> findEmployeeById(int id){
        for(Employee e : employees){
            if(e.getId() == id){
                return Optional.of(e);
            }
        }
        return Optional.empty();
    }

    // update
    @Override
    public Employee updateEmployee(int id, Employee employee){
        for(int i = 0; i < employees.size(); i++){
            if(employees.get(i).getId() == id){
                employees.set(i, employee);
                return employee;
            }
        }
        throw new IllegalArgumentException("Employee con Id " + id + " no encontrada");
    }

    // delete
    @Override
    public void deleteEmployeeById(int id){
        boolean removed = employees.removeIf(e -> e.getId() == id);
        if(removed){
            System.out.println("Employee con id " + id + " ha sido eliminada.");
        } else {
            System.out.println("Employee con id " + id + " no encontrada.");
        }
    }

}