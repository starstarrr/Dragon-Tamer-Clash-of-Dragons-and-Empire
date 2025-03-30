package model;

import java.util.Calendar;
import java.util.Date;

/**
 * Represents an alarm system event.
 */
public class Event {
    private static final int HASH_CONSTANT = 13;
    private Date dateLogged;
    private String description;

    /**
     * Creates an event with the given description
     * and the current date/time stamp.
     * 
     * @param description a description of the event
     */
    public Event(String description) {
        dateLogged = Calendar.getInstance().getTime();
        this.description = description;
    }

    /**
     * Gets the date of this event (includes time).
     * 
     * @return the date of the event
     */
    public Date getDate() {
        return dateLogged;
    }

    /**
     * Gets the description of this event.
     * 
     * @return the description of the event
     */
    public String getDescription() {
        return description;
    }

    /**
     * Requires: other may be null or any Object
     * Modifies: nothing
     * Effects: returns true if this event is equal to the other object;
     * equality is based on dateLogged and description
     */
    @Override
    public boolean equals(Object other) {
        if (other == null) {
            return false;
        }

        if (other.getClass() != this.getClass()) {
            return false;
        }

        Event otherEvent = (Event) other;

        return (this.dateLogged.equals(otherEvent.dateLogged) 
            &&
                this.description.equals(otherEvent.description));
    }

    /**
     * Requires: nothing
     * Modifies: nothing
     * Effects: returns the hash code of this event, based on dateLogged and
     * description
     */
    @Override
    public int hashCode() {
        return (HASH_CONSTANT * dateLogged.hashCode() + description.hashCode());
    }

    /**
     * Requires: nothing
     * Modifies: nothing
     * Effects: returns the string representation of the event (its description)
     */
    @Override
    public String toString() {
        return description;
    }
}