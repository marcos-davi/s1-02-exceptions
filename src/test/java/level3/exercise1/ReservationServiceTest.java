package level3.exercise1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ReservationServiceTest {

    private ReservationService service;

    @BeforeEach
    void setUp() {
        service = new ReservationService(5, 8);
    }

    @Test
    void shouldRejectNonPositiveCinemaDimensions() {
        assertThatThrownBy(() -> new ReservationService(0, 8))
                .isInstanceOf(InvalidSeatException.class);

        assertThatThrownBy(() -> new ReservationService(5, -1))
                .isInstanceOf(InvalidSeatException.class);
    }

    @Test
    void shouldReserveSeatAndTrimPersonName() {
        service.reserveSeat(2, 4, "  Ana  ");

        List<Seat> allSeats = service.getAllSeats();
        assertThat(allSeats)
                .hasSize(1)
                .first()
                .satisfies(seat -> {
                    assertThat(seat.getRow()).isEqualTo(2);
                    assertThat(seat.getSeat()).isEqualTo(4);
                    assertThat(seat.getPersonName()).isEqualTo("Ana");
                });
    }

    @Test
    void shouldMatchSeatByRowAndSeatNumberInEquals() {
        Seat first = new Seat(2, 4, "Ana");
        Seat samePositionDifferentPerson = new Seat(2, 4, "Luis");

        assertThat(first)
                .isEqualTo(samePositionDifferentPerson)
                .hasSameHashCodeAs(samePositionDifferentPerson);
    }

    @Test
    void shouldThrowWhenReservingAlreadyTakenSeat() {
        service.reserveSeat(1, 1, "Ana");

        assertThatThrownBy(() -> service.reserveSeat(1, 1, "Luis"))
                .isInstanceOf(SeatAlreadyTakenException.class);
    }

    @Test
    void shouldThrowWhenSeatIsOutOfRange() {
        assertThatThrownBy(() -> service.reserveSeat(0, 1, "Ana"))
                .isInstanceOf(InvalidSeatException.class);

        assertThatThrownBy(() -> service.reserveSeat(6, 1, "Ana"))
                .isInstanceOf(InvalidSeatException.class);
    }

    @Test
    void shouldCancelSingleSeatAndReleaseItForFutureReservation() {
        service.reserveSeat(3, 5, "Ana");
        service.cancelSeat(3, 5);

        assertThat(service.getAllSeats()).isEmpty();
        assertThatThrownBy(() -> service.cancelSeat(3, 5))
                .isInstanceOf(SeatAlreadyEmptyException.class);

        service.reserveSeat(3, 5, "Luis");
        assertThat(service.getSeatsByPerson("Luis")).hasSize(1);
    }

    @Test
    void shouldCancelAllReservationsByPerson() {
        service.reserveSeat(1, 2, "Ana");
        service.reserveSeat(2, 3, "Ana");
        service.reserveSeat(4, 4, "Luis");

        service.cancelAllByPerson("Ana");

        assertThat(service.getSeatsByPerson("Ana")).isEmpty();
        assertThat(service.getAllSeats())
                .extracting(Seat::getPersonName)
                .containsExactly("Luis");
    }

    @Test
    void shouldThrowWhenCancellingAllSeatsForPersonWithNone() {
        assertThatThrownBy(() -> service.cancelAllByPerson("Ana"))
                .isInstanceOf(SeatAlreadyEmptyException.class);
    }
}