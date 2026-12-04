package fr.fms.spring_meeting_room.dao;

import fr.fms.spring_meeting_room.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByMeetingRoomName(String name);
    List<Reservation> findByStartDateTimeGreaterThanEqualAndStartDateTimeLessThan(
            LocalDateTime start,
            LocalDateTime end
    );
    List<Reservation> findByMeetingRoomCapacityGreaterThanEqual(int minCapacity);
}
