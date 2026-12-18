package edu.campus.booking.room;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Room {
    @Id private Long id;
    private String name;
    private String building;
    private int capacity;
    private boolean restricted;

    protected Room() {}

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getBuilding() { return building; }
    public int getCapacity() { return capacity; }
    public boolean isRestricted() { return restricted; }
}
