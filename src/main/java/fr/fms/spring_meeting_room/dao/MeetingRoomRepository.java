package fr.fms.spring_meeting_room.dao;

import fr.fms.spring_meeting_room.entities.MeetingRoom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MeetingRoomRepository extends JpaRepository<MeetingRoom, Long> {
}
