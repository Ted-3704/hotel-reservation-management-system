package service;

import model.Customer;
import model.IRoom;
import model.Reservation;

import java.util.*;

public class ReservationService {

    private static ReservationService reservationService = null;

    private final Map<String, IRoom> rooms;
    private final Collection<Reservation> reservations;

    private ReservationService() {

        rooms = new HashMap<>();
        reservations = new ArrayList<>();
    }

    public static ReservationService getInstance() {

        if (reservationService == null) {
            reservationService = new ReservationService();
        }

        return reservationService;
    }

    public void addRoom(IRoom room) {

        if (rooms.containsKey(room.getRoomNumber())) {

            throw new IllegalArgumentException(
                    "Room already exists."
            );
        }

        rooms.put(room.getRoomNumber(), room);
    }

    public IRoom getRoom(String roomId) {
        return rooms.get(roomId);
    }

    public Reservation reserveRoom(Customer customer,
                                   IRoom room,
                                   Date checkInDate,
                                   Date checkOutDate) {

        for (Reservation reservation : reservations) {

            if (reservation.getRoom()
                    .getRoomNumber()
                    .equals(room.getRoomNumber())) {

                boolean overlapping =
                        checkInDate.before(
                                reservation.getCheckOutDate())
                                &&
                                checkOutDate.after(
                                        reservation.getCheckInDate());

                if (overlapping) {

                    throw new IllegalArgumentException(
                            "Room is already booked for these dates."
                    );
                }
            }
        }

        Reservation reservation =
                new Reservation(
                        customer,
                        room,
                        checkInDate,
                        checkOutDate
                );

        reservations.add(reservation);

        return reservation;
    }

    public Collection<IRoom> findRooms(Date checkInDate,
                                       Date checkOutDate) {

        Collection<IRoom> availableRooms =
                new ArrayList<>();

        for (IRoom room : rooms.values()) {

            boolean isAvailable = true;

            for (Reservation reservation : reservations) {

                if (reservation.getRoom()
                        .getRoomNumber()
                        .equals(room.getRoomNumber())) {

                    boolean overlapping =
                            checkInDate.before(
                                    reservation.getCheckOutDate())
                                    &&
                                    checkOutDate.after(
                                            reservation.getCheckInDate());

                    if (overlapping) {

                        isAvailable = false;
                        break;
                    }
                }
            }

            if (isAvailable) {
                availableRooms.add(room);
            }
        }

        return availableRooms;
    }

    public Collection<IRoom> findAlternativeRooms(
            Date checkInDate,
            Date checkOutDate) {

        Date alternativeCheckIn =
                getRecommendedCheckInDate(checkInDate);

        Date alternativeCheckOut =
                getRecommendedCheckOutDate(checkOutDate);

        return findRooms(
                alternativeCheckIn,
                alternativeCheckOut
        );
    }

    public Date getRecommendedCheckInDate(
            Date checkInDate) {

        Calendar calendar =
                Calendar.getInstance();

        calendar.setTime(checkInDate);

        calendar.add(Calendar.DATE, 7);

        return calendar.getTime();
    }

    public Date getRecommendedCheckOutDate(
            Date checkOutDate) {

        Calendar calendar =
                Calendar.getInstance();

        calendar.setTime(checkOutDate);

        calendar.add(Calendar.DATE, 7);

        return calendar.getTime();
    }

    public Collection<Reservation>
    getCustomersReservation(Customer customer) {

        Collection<Reservation> customerReservations =
                new ArrayList<>();

        for (Reservation reservation : reservations) {

            if (reservation.getCustomer()
                    .getEmail()
                    .equals(customer.getEmail())) {

                customerReservations.add(reservation);
            }
        }

        return customerReservations;
    }

    public Collection<IRoom> getAllRooms() {
        return rooms.values();
    }

    public void printAllReservation() {

        for (Reservation reservation : reservations) {

            System.out.println(reservation);
        }
    }
}