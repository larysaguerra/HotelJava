package application.configuration;

import application.domain.Guest;
import application.repository.BedRoomRepository;
import application.repository.BedRoomTypeRepository;
import application.repository.EmployeeRepository;
import application.repository.GuestRepository;
import application.service.*;
import application.service.outputs.*;
import application.service.ports.BedRoomRepositoryPort;
import application.userinterface.MenuApp;
import application.view.BedRoomView;
import application.view.EmployeeView;
import application.view.GuestView;

public class Config {

    public static MenuApp createMenuApp(){
        // Guests
        GuestRepository guestRepository = new GuestRepository();
        GuestService guestService = new GuestServiceImpl(guestRepository);
        GuestAdminService guestAdminService = new GuestAdminServiceImpl(guestRepository);
        GuestView guestView = new GuestView(guestService, guestAdminService );

        // Employees
        EmployeeRepository employeeRepository = new EmployeeRepository();
        EmployeeService employeeService = new EmployeeServiceImpl(employeeRepository);
        EmployeeAdminService employeeAdminService = new EmployeeAdminServiceImpl(employeeRepository);
        EmployeeView employeeView = new EmployeeView(employeeService, employeeAdminService);

        // BedRooms (ports usage retained)
        BedRoomTypeRepository bedRoomTypeRepository = new BedRoomTypeRepository();
        BedRoomRepositoryPort bedRoomRepositoryPort = new BedRoomRepository();
        BedRoomService bedRoomService = new BedRoomServiceImp(bedRoomRepositoryPort, bedRoomTypeRepository);
        BedRoomView bedRoomView = new BedRoomView(bedRoomService);

        return new MenuApp(guestView, employeeView, bedRoomView);

    }






}
