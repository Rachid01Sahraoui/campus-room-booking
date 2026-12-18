package edu.campus.booking.booking;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookingRepository extends JpaRepository<Booking, Long> {

	@Query("""
			select b from Booking b
			join fetch b.room
			where b.bookingDate = :date
			order by b.startTime asc, b.room.name asc
			""")
	List<Booking> findForDate(@Param("date") LocalDate date);

	/**
	 * Counts bookings of {@code roomId} on {@code date} that share at least one
	 * moment with the half-open interval [{@code startTime}, {@code endTime}).
	 */
	@Query("""
			select count(b) from Booking b
			where b.room.id = :roomId
			  and b.bookingDate = :date
			  and b.startTime < :endTime
			  and b.endTime > :startTime
			""")
	long countOverlapping(@Param("roomId") Long roomId, @Param("date") LocalDate date,
			@Param("startTime") LocalTime startTime, @Param("endTime") LocalTime endTime);

}
