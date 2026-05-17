package microsoftCalender;

import java.util.List;

public class Events {

    private Integer eventId;
    private String description;
    private User createdBy;
    private List<User> attendees;
    private Long startTime;
    private Long endTime;
    private Integer duration;

    public Events(Integer eventId, String description, User createdBy, List<User> attendees, Long startTime, Long endTime, Integer duration) {
        this.eventId = eventId;
        this.description = description;
        this.createdBy = createdBy;
        this.attendees = attendees;
        this.startTime = startTime;
        this.endTime = endTime;
        this.duration = duration;
    }

    public Integer getEventId() {
        return eventId;
    }

    public void setEventId(Integer eventId) {
        this.eventId = eventId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<User> getAttendees() {
        return attendees;
    }

    public void setAttendees(List<User> attendees) {
        this.attendees = attendees;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
    }

    public Long getStartTime() {
        return startTime;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Long getEndTime() {
        return endTime;
    }

    public void setEndTime(Long endTime) {
        this.endTime = endTime;
    }
}
