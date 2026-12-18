package edu.campus.booking.room;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * A bookable space on campus.
 */
@Entity
@Table(name = "rooms")
public class Room {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private String name;

	@Column(nullable = false)
	private String building;

	@Column(nullable = false)
	private int capacity;

	/**
	 * Restricted rooms can only be booked by staff members.
	 */
	@Column(nullable = false)
	private boolean restricted;

	protected Room() {
		// for JPA
	}

	public Room(String name, String building, int capacity, boolean restricted) {
		this.name = name;
		this.building = building;
		this.capacity = capacity;
		this.restricted = restricted;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getBuilding() {
		return building;
	}

	public int getCapacity() {
		return capacity;
	}

	public boolean isRestricted() {
		return restricted;
	}

}
