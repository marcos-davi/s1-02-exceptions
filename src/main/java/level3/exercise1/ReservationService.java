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

    public void reserveSeat(int row, int seat, String name) {

    }

    public void cancelSeat(int row, int seat) {

    }

    public void cancelAllByPerson(String name) {

    }

    private void getAllSeats() {

    }

    private void getSeatsByPerson(String name) {

    }


}
