package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.user.User;
import jakarta.persistence.*;
import java.time.*;

@Entity
public class Booking {
    public enum Status { ACTIVE, CANCELLED }

    @Id @GeneratedValue private Long id;
    @ManyToOne(optional=false) private Room room;
    private int ownerId;
    private String ownerName;
    private LocalDate dayOfUse;
    private LocalTime starts;
    private LocalTime ends;
    private LocalDateTime createdAt;
    private LocalDateTime cancelledAt;
    @Enumerated(EnumType.STRING) private Status status = Status.ACTIVE;

    protected Booking() {}

    Booking(Room room, User user, LocalDate day, LocalTime start, LocalTime end, LocalDateTime now) {
        this.room = room;
        ownerId = user.id();
        ownerName = user.name();
        dayOfUse = day;
        starts = start;
        ends = end;
        createdAt = now;
    }

    public Long getId() { return id; }
    public Room getRoom() { return room; }
    public LocalDate getDayOfUse() { return dayOfUse; }
    public LocalTime getStarts() { return starts; }
    public LocalTime getEnds() { return ends; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getCancelledAt() { return cancelledAt; }
    public Status getStatus() { return status; }
    public String summary() { return ownerName + " · " + starts + "–" + ends; }

    public boolean overlaps(long roomId, LocalTime start, LocalTime end) {
        return room.getId() == roomId && start.isBefore(ends) && end.isAfter(starts);
    }

    public String phase(LocalDateTime now) {
        if (status == Status.CANCELLED) return "Cancelled";
        if (dayOfUse.atTime(starts).isAfter(now)) return "Upcoming";
        return dayOfUse.atTime(ends).isAfter(now) ? "In progress" : "Past";
    }

    boolean ownedBy(User user) { return user.id() == ownerId; }

    public boolean cancellable(LocalDateTime now) {
        return status == Status.ACTIVE && dayOfUse.atTime(starts).isAfter(now);
    }

    void cancel(LocalDateTime now) {
        if (!cancellable(now)) throw new IllegalStateException("Not cancellable");
        cancelledAt = now;
        status = Status.CANCELLED;
    }
}
