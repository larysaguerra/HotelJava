package application.view;

import application.domain.Employee;
import application.service.outputs.EmployeeAdminService;
import application.service.outputs.EmployeeService;
import application.util.FormValidationUtil;

import java.util.List;

public class EmployeeView {

    private final EmployeeService employeeService;
    private final EmployeeAdminService employeeAdminService;

    public EmployeeView(EmployeeService employeeService, EmployeeAdminService employeeAdminService) {
        this.employeeService = employeeService;
        this.employeeAdminService = employeeAdminService;
    }

    public void createEmployee() {
        System.out.println("Crear empleado");
        try {
            int id = FormValidationUtil.validateInt("Ingrese el Id del empleado");
            String name = FormValidationUtil.validateString("Ingrese el nombre");
            String lastName = FormValidationUtil.validateString("Ingrese el apellido");
            String email = FormValidationUtil.validateString("Ingrese el correo electrónico");
            String password = FormValidationUtil.validateString("Ingrese la contrasena");
            String activeInput = FormValidationUtil.validateString("¿Está activo? (true/false)");
            boolean active = Boolean.parseBoolean(activeInput);
            String position = FormValidationUtil.validateString("Ingrese el cargo");
            double salary = FormValidationUtil.validateDouble("Ingrese el salario");

            //int id, String name, String lastName, String email, String password, Boolean state, String position, double salary
            employeeService.createEmployee(id, name, lastName, email, password, active, position, salary);
            System.out.println("Empleado creado: " + id);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void getAllEmployees() {
        System.out.println("Mostrando todos los empleados...");
        List<Employee> employees = employeeAdminService.getEmployees();
        for (Employee e : employees) {
            System.out.println(e.getId() + " " + e.getName() + " " + e.getLastName() + " "
                    + e.getEmail() + " "+ e.getState() + " " + e.getPosition() + " " + e.getSalary());
        }
    }

    public void getEmployeeById() {
        System.out.println("Buscar empleado por Id");
        try {
            int id = FormValidationUtil.validateInt("Ingrese el id del empleado");
            Employee employee = employeeService.getEmployeeById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Empleado no encontrado"));
            System.out.println(employee.getId() + " " + employee.getName() + " " + employee.getLastName() + " "
                    + employee.getEmail() + " "+ employee.getState() + " " + employee.getPosition() + " " + employee.getSalary());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void updateEmployee() {
        System.out.println("Actualizar empleado");
        try {
            int id = FormValidationUtil.validateInt("Ingrese el id del empleado a actualizar");
            Employee current = employeeService.getEmployeeById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Empleado no existe"));

            String name = current.getName();
            String lastName = current.getLastName();
            String email = current.getEmail();
            String password = current.getPassword();
            boolean state = current.getState();
            String position = current.getPosition();
            double salary = current.getSalary();

            System.out.println("Empleado actual:\n" +
                    "Id: " + id + "\n" +
                    "Nombre: " + name + "\n" +
                    "Apellido: " + lastName + "\n" +
                    "Email: " + email + "\n" +
                    "Activo: " + state + "\n" +
                    "Cargo: " + position + "\n" +
                    "Salario: " + salary);

            int option = FormValidationUtil.validateInt("Seleccione campo a actualizar:\n1. Nombre\n2. Apellido\n3. Estado\n4. Cargo \n5. Salario\n");

            switch (option) {
                case 1:
                    name = FormValidationUtil.validateString("Nuevo nombre");
                    break;
                case 2:
                    lastName = FormValidationUtil.validateString("Nuevo apellido");
                    break;
                case 3:
                    String activeInput = FormValidationUtil.validateString("¿Está activo? (true/false)");
                    state = Boolean.parseBoolean(activeInput);
                    break;
                case 4:
                    position = FormValidationUtil.validateString("Nuevo cargo");
                    break;
                case 5:
                    salary = FormValidationUtil.validateDouble("Nuevo salario");
                    break;
                default:
                    System.out.println("Opción no válida");
                    return;
            }

            employeeService.updateEmployee(id, name, lastName, email, password, state, position, salary);
            System.out.println("Empleado actualizado: " + id);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteEmployeeById() {
        System.out.println("Eliminar empleado");
        int id = FormValidationUtil.validateInt("Ingrese el id del empleado a eliminar");
        employeeAdminService.deleteEmployee(id);
        System.out.println("Operación de eliminación solicitada para id: " + id);
    }

}