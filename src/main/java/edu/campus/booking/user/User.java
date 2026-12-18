package edu.campus.booking.user;

public record User(int id, String name, String email, Role role) {
    public enum Role { STUDENT, STAFF }

    public boolean staff() { return role == Role.STAFF; }

    public String label() { return name + " · " + (staff() ? "Staff" : "Student"); }
}
