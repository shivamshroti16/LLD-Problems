package microsoftCalender.services.impl;

import microsoftCalender.Events;
import microsoftCalender.Outlook;
import microsoftCalender.User;
import microsoftCalender.services.ManageEventService;

import java.util.List;

public class ManageEventServiceImpl implements ManageEventService {


    private Outlook outlook;

    public ManageEventServiceImpl() {
        this.outlook = new Outlook();
    }

    @Override
    public void createEvent(User organizer, List<User> attendees, String description, Long startTime, Long endTime) {
        Events event = new Events(1, description, organizer , attendees, startTime, endTime, (int)(endTime - startTime)/60000);
        outlook.addEvent(event);

    }

    @Override
    public void updateEvent() {
        // TODO Auto-generated method stub

    }

    @Override
    public void deleteEvent() {
        // TODO Auto-generated method stub

    }

    @Override
    public void getEventDetails() {
        for(Events event: outlook.getEventsList()){
            System.out.println("The event is: "+ event.getDescription());
        }

    }

    @Override
    public void sendInvitation() {
        // TODO Auto-generated method stub

    }

    @Override
    public void reactToInvitation() {
        // TODO Auto-generated method stub

    }
}
