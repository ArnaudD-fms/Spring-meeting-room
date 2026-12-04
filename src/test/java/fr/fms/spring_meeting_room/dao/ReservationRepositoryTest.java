package fr.fms.spring_meeting_room.dao;

import fr.fms.spring_meeting_room.entities.MeetingRoom;
import fr.fms.spring_meeting_room.entities.Reservation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.Parameter;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@DataJpaTest
class ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private TestEntityManager entityManager;

    private MeetingRoom roomA;
    private MeetingRoom roomB;
    private Reservation reservation1;
    private Reservation reservation2;
    private Reservation reservation3;

    private MeetingRoom createMeetingRoom(String name) {
        MeetingRoom room = new MeetingRoom();
        room.setName(name);

        entityManager.persist(room);

        return room;
    }

    private Reservation createReservation(
            MeetingRoom room,
            LocalDateTime start,
            LocalDateTime end
    ) {
        Reservation reservation = new Reservation();

        reservation.setMeetingRoom(room);
        reservation.setStartDateTime(start);
        reservation.setEndDateTime(end);

        entityManager.persist(reservation);

        return reservation;
    }

    @BeforeEach
    void setUp() {
        roomA = createMeetingRoom("Salle A");
        roomA.setCapacity(30);
        roomB = createMeetingRoom("Salle B");
        roomB.setCapacity(50);

        reservation1 = createReservation(
                roomA,
                LocalDateTime.of(2026, 12, 10, 9, 0),
                LocalDateTime.of(2026, 12, 10, 10, 0)
        );

        reservation2 = createReservation(
                roomA,
                LocalDateTime.of(2026, 12, 10, 14, 0),
                LocalDateTime.of(2026, 12, 10, 15, 0)
        );

        reservation3 = createReservation(
                roomB,
                LocalDateTime.of(2026, 12, 11, 9, 0),
                LocalDateTime.of(2026, 12, 11, 10, 0)
        );

        entityManager.flush();
        entityManager.clear();
    }

    @Test
    void shouldFindReservationsByMeetingRoomName() {
        // Given : préparation des données
        String roomName = roomA.getName();

        // When : exécution de la requête
        List<Reservation> results =
                reservationRepository.findByMeetingRoomName(
                        roomA.getName()
                );
        // Then : vérification des résultats
        assertThat(results)
                .extracting(Reservation::getId)
                .containsExactlyInAnyOrder(
                        reservation1.getId(),
                        reservation2.getId()
                );

    }

    @Test
    void shouldFindReservationByDate() {
        // Given
        LocalDate date = LocalDate.of(2026, 12, 10);

        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();

        // When
        List<Reservation> results =
                reservationRepository
                        .findByStartDateTimeGreaterThanEqualAndStartDateTimeLessThan(
                                start,
                                end
                        );

        // Then
        assertThat(results)
                .extracting(Reservation::getId)
                .containsExactlyInAnyOrder(
                        reservation1.getId(),
                        reservation2.getId()
                );
    }

    @ParameterizedTest
    @CsvSource({
            "20, 3",
            "40, 1",
            "60, 0"
    })
    void shouldFindReservationByMeetingRoomCapacity(
            int minCapacity,
            int expectedCount
    ) {
        // When
        List<Reservation> results =
                reservationRepository
                        .findByMeetingRoomCapacityGreaterThanEqual(
                                minCapacity
                        );

        // Then
        assertThat(results).hasSize(expectedCount);

        assertThat(results)
                .allMatch(r ->
                        r.getMeetingRoom().getCapacity() >= minCapacity
                );
    }
}