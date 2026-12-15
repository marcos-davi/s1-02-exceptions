package level3.exercise1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ReservationServiceTest {

    private ReservationService service;

    @BeforeEach
    void setUp() {
        // Sala limpia de 5 filas y 8 butacas por fila antes de cada test
        service = new ReservationService(5, 8);
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "   ", "\t\n"})
    void shouldThrowInvalidPersonNameWhenNameIsNullOrBlank(String invalidName) {
        // Verifica que reservar con nombre nulo o en blanco lanza InvalidPersonNameException
        assertThatThrownBy(() -> service.reserveSeat(1, 1, invalidName))
                .isInstanceOf(InvalidPersonNameException.class)
                .hasMessage("Person name cannot be empty.");

        // Comprueba que la butaca sigue libre tras el error
        assertThat(service.getAllSeats()).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"Ana1", "123", "Carlos 2", "Seat 10"})
    void shouldThrowInvalidPersonNameWhenNameContainsDigits(String nameWithDigits) {
        // Verifica que nombres con dígitos son rechazados por validatePersonName
        assertThatThrownBy(() -> service.reserveSeat(2, 3, nameWithDigits))
                .isInstanceOf(InvalidPersonNameException.class)
                .hasMessage("Person name must not contain numbers.");

        assertThat(service.getAllSeats()).isEmpty();
    }

    @Test
    void shouldThrowInvalidPersonNameOnQueryAndCancelAllWhenNameIsInvalid() {
        // Asegura que getSeatsByPerson y cancelAllByPerson también validan el nombre
        assertThatThrownBy(() -> service.getSeatsByPerson("   "))
                .isInstanceOf(InvalidPersonNameException.class);

        assertThatThrownBy(() -> service.cancelAllByPerson("Ana99"))
                .isInstanceOf(InvalidPersonNameException.class);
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