package edu.campus.booking.booking;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Bookings extends JpaRepository<Booking, Long> {
    List<Booking> findByDayOfUseAndStatusOrderByStarts(LocalDate day, Booking.Status status);

    List<Booking> findByOwnerIdOrderByDayOfUseDescStartsDesc(int ownerId);

    default List<Booking> active(LocalDate day) {
        return findByDayOfUseAndStatusOrderByStarts(day, Booking.Status.ACTIVE);
    }

    @org.springframework.data.jpa.repository.Lock(jakarta.persistence.LockModeType.PESSIMISTIC_WRITE)
    java.util.Optional<Booking> findLockedById(Long id);
}
