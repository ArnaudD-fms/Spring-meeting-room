package fr.fms.spring_meeting_room.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Reservation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;

    @ManyToOne(optional = false)
    private MeetingRoom meetingRoom;

    public Reservation() {}

    public Reservation(LocalDateTime startDateTime, LocalDateTime endDateTime, MeetingRoom meetingRoom) {
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.meetingRoom = meetingRoom;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public void setEndDateTime(LocalDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    public MeetingRoom getMeetingRoom() {
        return meetingRoom;
    }

    public void setMeetingRoom(MeetingRoom meetingRoom) {
        this.meetingRoom = meetingRoom;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "startDateTime=" + startDateTime +
                ", endDateTime=" + endDateTime +
                ", meetingRoom=" + meetingRoom +
                '}';
    }
}
