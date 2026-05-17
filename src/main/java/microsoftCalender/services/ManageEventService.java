package microsoftCalender.services;

import microsoftCalender.User;

import java.util.List;

public interface ManageEventService {

    void createEvent(User organizer, List<User> attendees, String description, Long startTime, Long endTime);
    void updateEvent();
    void deleteEvent();
    void getEventDetails();
    void sendInvitation();
    void reactToInvitation();

}
