package microsoftCalender;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


public class Outlook {

    List<Events> eventsList;

    public Outlook() {
        this.eventsList = new ArrayList<>();
    }

    public List<Events> getEventsList() {
        return eventsList;
    }

    public void setEventsList(List<Events> eventsList) {
        this.eventsList = eventsList;
    }

    public void addEvent(Events event) {
        this.eventsList.add(event);
    }
}
