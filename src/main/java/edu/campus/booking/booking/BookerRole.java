package edu.campus.booking.booking;

/**
 * Who is making the booking, from the point of view of room access.
 * <p>
 * Placeholder until real authentication exists: the role is self-declared on the
 * form and must never be trusted as a security boundary.
 */
public enum BookerRole {

	STUDENT("Student"),

	STAFF("Staff");

	private final String label;

	BookerRole(String label) {
		this.label = label;
	}

	public String getLabel() {
		return label;
	}

}
