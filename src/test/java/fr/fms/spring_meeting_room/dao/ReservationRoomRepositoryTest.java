package fr.fms.spring_meeting_room.dao;

import fr.fms.spring_meeting_room.entities.MeetingRoom;
import fr.fms.spring_meeting_room.entities.Reservation;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@DataJpaTest
class ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void shouldFindReservationsByMeetingRoomName() {
        // Given : préparation des données
        MeetingRoom roomA = new MeetingRoom();
        roomA.setName("Salle A");
        entityManager.persist(roomA);

        MeetingRoom roomB = new MeetingRoom();
        roomB.setName("Salle B");
        entityManager.persist(roomB);

        Reservation reservation1 = new Reservation();
        reservation1.setMeetingRoom(roomA);
        reservation1.setStartDateTime(
                LocalDateTime.of(2026, 12, 10, 9, 0)
        );
        reservation1.setEndDateTime(
                LocalDateTime.of(2026, 12, 10, 10, 0)
        );
        entityManager.persist(reservation1);

        Reservation reservation2 = new Reservation();
        reservation2.setMeetingRoom(roomA);
        reservation2.setStartDateTime(
                LocalDateTime.of(2026, 12, 10, 14, 0)
        );
        reservation2.setEndDateTime(
                LocalDateTime.of(2026, 12, 10, 15, 0)
        );
        entityManager.persist(reservation2);

        entityManager.flush();
        entityManager.clear();

        // When : exécution de la requête
        List<Reservation> results =
                reservationRepository.findByMeetingRoomName(
                        roomA.getName()
                );
        // Then : vérification des résultats
        assertThat(results).hasSize(2);

        assertThat(results.getFirst().getId())
                .isEqualTo(reservation1.getId());

        assertThat(results.get(1).getId())
                .isEqualTo(reservation2.getId());

    }
}