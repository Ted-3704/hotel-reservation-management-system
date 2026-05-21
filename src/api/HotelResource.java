package api;

import model.Customer;
import model.IRoom;
import model.Reservation;
import service.CustomerService;
import service.ReservationService;

import java.util.Collection;
import java.util.Date;

public class HotelResource {

    private static HotelResource hotelResource = null;

    private final CustomerService customerService;
    private final ReservationService reservationService;

    private HotelResource() {

        customerService = CustomerService.getInstance();
        reservationService = ReservationService.getInstance();
    }

    public static HotelResource getInstance() {

        if (hotelResource == null) {
            hotelResource = new HotelResource();
        }

        return hotelResource;
    }

    public Customer getCustomer(String email) {

        return customerService.getCustomer(email);
    }

    public void createACustomer(String email,
                                String firstName,
                                String lastName) {

        customerService.addCustomer(
                email,
                firstName,
                lastName
        );
    }

    public IRoom getRoom(String roomNumber) {

        return reservationService.getRoom(roomNumber);
    }

    public Reservation bookARoom(String customerEmail,
                                 IRoom room,
                                 Date checkInDate,
                                 Date checkOutDate) {

        if (checkInDate.before(new Date())) {

            throw new IllegalArgumentException(
                    "Check-in date cannot be in the past."
            );
        }

        if (!checkOutDate.after(checkInDate)) {

            throw new IllegalArgumentException(
                    "Check-out date must be after check-in date."
            );
        }

        Customer customer =
                customerService.getCustomer(customerEmail);

        if (customer == null) {

            throw new IllegalArgumentException(
                    "Customer does not exist."
            );
        }

        return reservationService.reserveRoom(
                customer,
                room,
                checkInDate,
                checkOutDate
        );
    }

    public Collection<Reservation>
    getCustomersReservations(String customerEmail) {

        Customer customer =
                customerService.getCustomer(customerEmail);

        if (customer == null) {

            throw new IllegalArgumentException(
                    "Customer not found."
            );
        }

        return reservationService
                .getCustomersReservation(customer);
    }

    public Collection<IRoom> findARoom(Date checkIn,
                                       Date checkOut) {

        return reservationService.findRooms(
                checkIn,
                checkOut
        );
    }

    public Collection<IRoom> findAlternativeRooms(
            Date checkIn,
            Date checkOut) {

        return reservationService.findAlternativeRooms(
                checkIn,
                checkOut
        );
    }

    public Date getRecommendedCheckInDate(
            Date checkIn) {

        return reservationService
                .getRecommendedCheckInDate(
                        checkIn
                );
    }

    public Date getRecommendedCheckOutDate(
            Date checkOut) {

        return reservationService
                .getRecommendedCheckOutDate(
                        checkOut
                );
    }
}