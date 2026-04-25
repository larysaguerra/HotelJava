package application.view;

import application.domain.Guest;
import application.service.outputs.GuestAdminService;
import application.service.outputs.GuestService;
import application.util.FormValidationUtil;

import java.util.List;

public class GuestView {

    private final GuestService guestService;
    private final GuestAdminService guestAdminService;

    public GuestView(GuestService guestService, GuestAdminService guestAdminService) {
        this.guestAdminService = guestAdminService;
        this.guestService = guestService;
    }

    public void createGuest() {
        System.out.println("Crear huésped");
        try {
            int id = FormValidationUtil.validateInt("Ingrese el Id del huésped");
            String name = FormValidationUtil.validateString("Ingrese el nombre");
            String lastName = FormValidationUtil.validateString("Ingrese el apellido");
            String email = FormValidationUtil.validateString("Ingrese el correo electrónico");
            String phone = FormValidationUtil.validateString("Ingrese el teléfono");
            String activeInput = FormValidationUtil.validateString("¿Está activo? (true/false)");
            boolean active = Boolean.parseBoolean(activeInput);
            String city = FormValidationUtil.validateString("Ingrese la ciudad");
            String type = FormValidationUtil.validateString("Ingrese el tipo de huésped (p.ej. Nuevo, Frecuente)");

            guestService.createGuest(id, name, lastName, email, phone, active, city, type);
            System.out.println("Huésped creado: " + id);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void getAllGuests() {
        System.out.println("Mostrando todos los huéspedes...");
        List<Guest> guests = guestAdminService.getGuests();
        for (Guest g : guests) {
            System.out.println(g.getId() + " " + g.getName() + " " + g.getLastName() + " "
                    + g.getEmail() + " " + g.getState() + " " + g.getOrigin() + " " + g.getGuestType());
        }
    }

    public void getGuestById() {
        System.out.println("Buscar huésped por Id");
        try {
            int id = FormValidationUtil.validateInt("Ingrese el id del huésped");
            Guest guest = guestService.getGuestById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Huésped no encontrado"));
            System.out.println(guest.getId() + " " + guest.getName() + " " + guest.getLastName() + " "
                    + guest.getEmail() + " " + guest.getState() + " " + guest.getOrigin() + " " + guest.getGuestType());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void updateGuest() {
        System.out.println("Actualizar huésped");
        try {
            int id = FormValidationUtil.validateInt("Ingrese el id del huésped a actualizar");
            Guest current  = guestService.getGuestById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Huésped no existe"));

            String name = current.getName();
            String lastName = current.getLastName();
            String email = current.getEmail();
            String password = current.getPassword();
            Boolean state = current.getState();
            String origin = current.getOrigin();
            String guestType = current.getGuestType();

            System.out.println("Huésped actual:\n" +
                    "Id: " + id + "\n" +
                    "Nombre: " + name + "\n" +
                    "Apellido: " + lastName + "\n" +
                    "Email: " + email + "\n" +
                    "Estado: " + state + "\n" +
                    "Origen: " + origin + "\n" +
                    "Tipo: " + guestType);

            int option = FormValidationUtil.validateInt("Seleccione campo a actualizar:\n1. Nombre\n2. Apellido\n3. Email\n4. Estado\n5. Origen\n6. Tipo\n");

            switch (option) {
                case 1:
                    name = FormValidationUtil.validateString("Nuevo nombre");
                    break;
                case 2:
                    lastName = FormValidationUtil.validateString("Nuevo apellido");
                    break;
                case 3:
                    email = FormValidationUtil.validateString("Nuevo email");
                    break;
                case 4:
                    String activeInput = FormValidationUtil.validateString("¿Está activo? (true/false)");
                    state = Boolean.parseBoolean(activeInput);
                    break;
                case 5:
                    origin = FormValidationUtil.validateString("Nuevo origen");
                    break;
                case 6:
                    guestType = FormValidationUtil.validateString("Nuevo tipo");
                    break;
                default:
                    System.out.println("Opción no válida");
                    return;
            }

            guestService.updateGuest(id, name, lastName, email, password, state, origin, guestType);
            System.out.println("Huésped actualizado: " + id);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteGuestById() {
        System.out.println("Eliminar huésped");
        int id = FormValidationUtil.validateInt("Ingrese el id del huésped a eliminar");
        guestService.deleteGuestById(id);
        System.out.println("Operación de eliminación solicitada para id: " + id);
    }

}