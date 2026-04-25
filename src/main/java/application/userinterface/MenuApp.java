package application.userinterface;

import application.view.BedRoomView;
import application.view.EmployeeView;
import application.view.GuestView;

import java.util.Scanner;

public class MenuApp {

    Scanner sc = new Scanner(System.in);

    private final GuestView guestView;
    private final EmployeeView employeeView;
    private final BedRoomView bedRoomView;

    public MenuApp(GuestView guestView, EmployeeView employeeView, BedRoomView bedRoomView) {
        this.guestView = guestView;
        this.employeeView = employeeView;
        this.bedRoomView = bedRoomView;
    }

    public void showMainMenu() {
        System.out.println("Bienvenido al Hotel Java");

        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("Menú Principal:");
            System.out.println("1. Gestión de Huespedes");
            System.out.println("2. Gestión de Empleados");
            System.out.println("3. Gestión de Habitaciones");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            String line = sc.nextLine().trim();
            int option;
            try {
                option = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida, intente de nuevo.");
                continue;
            }

            switch (option) {
                case 1:
                    showGuestMenu();
                    break;
                case 2:
                    showEmployeeMenu();
                    break;
                case 3:
                    showBedRoomMenu();
                    break;
                case 0:
                    System.out.println("Saliendo de la aplicación.");
                    running = false;
                    break;
                default:
                    System.out.println("Opción no válida, por favor seleccione una opción válida");
            }
        }
    }

    public void showGuestMenu() {

        System.out.println("Menu Huespedes");

        Boolean init = true;

        while (init) {

            System.out.println("Seleccione 1. Crear Huesped 2. Actualizar Huesped 3. Eliminar Huesped 4. Listar Huespedes 5. Buscar huesped por id 6. salir");
            int option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1:
                    System.out.println("Crear huesped");
                    guestView.createGuest();
                    break;
                case 2:
                    System.out.println("Actualizar Huesped");
                    guestView.updateGuest();
                    break;
                case 3:
                    System.out.println("Eliminar Huesped");
                    guestView.deleteGuestById();
                    break;
                case 4:
                    System.out.println("Listar Huespedes");
                    guestView.getAllGuests();
                    break;
                case 5:
                    System.out.println("Buscar huesped por id");
                    guestView.getGuestById();
                    break;
                case 6:
                    System.out.println("Saliendo del menu de huespedes");
                    init = false;
                    break;
                default:
                    System.out.println("Opcion no valida, por favor seleccione una opcion valida");

            }
        }
    }

    public void showEmployeeMenu() {

        System.out.println("Menu Empleados");

        Boolean init = true;

        while (init) {

            System.out.println("Seleccione 1. Crear Empleado 2. Actualizar Empleado 3. Eliminar Empleado 4. Listar Empleadoes 5. Buscar huesped por id 6. salir");
            int option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1:
                    System.out.println("Crear Empleado");
                    employeeView.createEmployee();
                    break;
                case 2:
                    System.out.println("Actualizar Empleado");
                    employeeView.updateEmployee();
                    break;
                case 3:
                    System.out.println("Eliminar Empleado");
                    employeeView.deleteEmployeeById();
                    break;
                case 4:
                    System.out.println("Listar Empleados");
                    employeeView.getAllEmployees();
                    break;
                case 5:
                    System.out.println("Buscar empleado por id");
                    employeeView.getEmployeeById();
                    break;
                case 6:
                    System.out.println("Saliendo del menu de empleados");
                    init = false;
                    break;
                default:
                    System.out.println("Opcion no valida, por favor seleccione una opcion valida");

            }
        }
    }

    public void showBedRoomMenu() {

        System.out.println("Menu Habitaciones");

        Boolean init = true;

        while (init) {

            System.out.println("Seleccione 1. Crear Habitaciones 3. Eliminar Habitaciones 4. Listar Hueabitaciones 5. Buscar habitaciones por id 6. salir");
            int option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1:
                    System.out.println("Crear huesped");
                    bedRoomView.createBedRoom();
                    break;
                case 2:
                    System.out.println("Actualizar Habitaciones");
                    bedRoomView.updateBedRoom();
                    break;
                case 3:
                    System.out.println("Eliminar Habitaciones");
                    bedRoomView.deleteBedRoomById();
                    break;
                case 4:
                    System.out.println("Listar Habitaciones");
                    bedRoomView.getAllBedRooms();
                    break;
                case 5:
                    System.out.println("Buscar habitaciones por id");
                    bedRoomView.getBedRoomById();
                    break;
                case 6:
                    System.out.println("Saliendo del menu de habitaciones");
                    init = false;
                    break;
                default:
                    System.out.println("Opcion no valida, por favor seleccione una opcion valida");

            }
        }
    }

}