package application.service;

import application.domain.Guest;
import application.repository.GuestRepository;
import application.service.outputs.GuestService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class GuestServiceImpl implements GuestService {

    Scanner sc = new Scanner(System.in);

    private final GuestRepository guestRepository;

    public GuestServiceImpl(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    @Override
    public Guest createGuest(int id, String name, String lastName, String email, String password, Boolean state, String origin, String guestType) {
        if (guestRepository.findGuestById(id).isPresent()) {
            throw new IllegalArgumentException("Ya existe un huésped con id: " + id);
        }

        Guest guest = new Guest(id, name, lastName, email, password, state, origin, guestType);
        guestRepository.saveGuest(guest);
        return guest;
    }

    @Override
    public Guest updateGuest(int id, String name, String lastName, String email, String password, Boolean state, String origin, String guestType) {
        Guest guest = guestRepository.findGuestById(id)
                .orElseThrow(() -> new IllegalArgumentException("Huésped no encontrado con id: " + id));

        guest.setName(name);
        guest.setLastName(lastName);
        guest.setEmail(email);
        guest.setPassword(password);
        guest.setState(state);
        guest.setOrigin(origin);
        guest.setGuestType(guestType);

        guestRepository.updateGuest(guest.getId(), guest);
        return guest;
    }

    @Override
    public Optional<Guest> getGuestById(int id) {
        return guestRepository.findGuestById(id);

    }

    @Override
    public List<Guest> getAllGuests() {
        return guestRepository.getAllGuests();
    }

    @Override
    public void deleteGuestById(int id) {
        guestRepository.deleteGuestById(id);
    }
}
