package edu.campus.booking.room;

import java.util.List;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Fills an empty database with the campus rooms.
 * <p>
 * Stands in for a room management back office until one exists.
 */
@Component
class RoomCatalog implements ApplicationRunner {

	private final RoomRepository rooms;

	RoomCatalog(RoomRepository rooms) {
		this.rooms = rooms;
	}

	@Override
	@Transactional
	public void run(ApplicationArguments args) {
		if (rooms.count() > 0) {
			return;
		}
		rooms.saveAll(List.of(
				new Room("Lecture Hall A", "Main Building", 120, false),
				new Room("Seminar Room 12", "Main Building", 24, false),
				new Room("Robotics Lab", "Engineering Wing", 16, false),
				new Room("Study Room 3", "Library", 6, false),
				new Room("Boardroom", "Administration", 12, true)));
	}

}
