package service;

import model.Passenger;
import java.util.*;

public class PassengerService {

    private List<Passenger> passengers = new ArrayList<>();

    private Map<Integer, Passenger> passengerMap = new HashMap<>();

    private Set<String> passports = new HashSet<>();

    // CREATE
    public boolean addPassenger(Passenger passenger) {

        if (passenger == null ||
                passenger.getPassportNumber() == null ||
                passenger.getPassportNumber().trim().isEmpty() ||
                passports.contains(passenger.getPassportNumber())) {

            return false;
        }

        passengers.add(passenger);

        passengerMap.put(passenger.getId(), passenger);

        passports.add(passenger.getPassportNumber());

        return true;
    }

    // READ
    public Passenger findPassenger(int id) {
        return passengerMap.get(id);
    }

    public List<Passenger> getAllPassengers() {
        return new ArrayList<>(passengers);
    }

    // UPDATE
    public boolean updatePassenger(int id,
                                   String name,
                                   String phone) {

        Passenger passenger = passengerMap.get(id);

        if (passenger == null) {
            return false;
        }

        passenger.setFullName(name);
        passenger.setPhone(phone);

        return true;
    }

    // DELETE
    public boolean deletePassenger(int id) {

        Passenger passenger = passengerMap.remove(id);

        if (passenger == null) {
            return false;
        }

        passengers.remove(passenger);

        passports.remove(passenger.getPassportNumber());

        return true;
    }

    // SHOW ALL
    public void showPassengers() {

        for (Passenger passenger : passengers) {
            System.out.println(passenger);
        }
    }
}
