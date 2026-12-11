package level3.exercise1;

import java.util.ArrayList;
import java.util.List;

public class ReservationService {
    private final int totalRows;
    private final int seatsPerRow;
    private final List<Seat> seats;

    public ReservationService(int totalRows, int seatsPerRow) {
        if (totalRows <= 0 || seatsPerRow <= 0) {
            throw new InvalidSeatException("Total rows and seats per row must be greater than zero.");
        }
        this.totalRows = totalRows;
        this.seatsPerRow = seatsPerRow;
        this.seats = new ArrayList<>();
    }


    public void reserveSeat(int row, int seat, String personName) {
        validateSeatPosition(row, seat);
        validatePersonName(personName);
        String cleanName = personName.trim();
        Seat seatToReserve = new Seat(row, seat, cleanName);
        if (seats.contains(seatToReserve)) {
            throw new SeatAlreadyTakenException("This seat is already reserved.");
        }
        seats.add(seatToReserve);
    }

    public void cancelSeat(int row, int seat) {
        validateSeatPosition(row, seat);
        Seat seatToCancel = new Seat(row, seat, "");
        boolean removed = seats.remove(seatToCancel);
        if (!removed) {
            throw new SeatAlreadyEmptyException("This seat is already empty.");
        }
    }

    public void cancelAllByPerson(String personName) {
        validatePersonName(personName);
        String cleanName = personName.trim();
        boolean removed = seats.removeIf(seat -> seat.getPersonName().equalsIgnoreCase(cleanName));
        if (!removed) {
            throw new SeatAlreadyEmptyException("No reservations found for person: " + cleanName);
        }
    }

    public List<Seat> getAllSeats() {
        return new ArrayList<>(seats);
    }

    public List<Seat> getSeatsByPerson(String personName) {
        validatePersonName(personName);
        String cleanName = personName.trim();
        List<Seat> personSeats = new ArrayList<>();
        for (Seat seat : seats) {
            if (seat.getPersonName().equalsIgnoreCase(cleanName)) {
                personSeats.add(seat);
            }
        }
        return personSeats;
    }

    private void validateSeatPosition(int row, int seat) {
        if (row < 1 || row > totalRows || seat < 1 || seat > seatsPerRow) {
            throw new InvalidSeatException(
                    "Invalid seat position: row " + row + ", seat " + seat +
                            " (valid rows: 1-" + totalRows + ", seats per row: 1-" + seatsPerRow + ")."
            );
        }
    }

    private void validatePersonName(String personName) {
        if (personName == null || personName.isBlank()) {
            throw new InvalidPersonNameException("Person name cannot be empty.");
        }
        for (int i = 0; i < personName.length(); i++) {
            if (Character.isDigit(personName.charAt(i))) {
                throw new InvalidPersonNameException("Person name must not contain numbers.");
            }
        }

    }

}
