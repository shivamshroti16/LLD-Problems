package microsoftCalender;


import microsoftCalender.services.impl.ManageEventServiceImpl;

import java.util.List;

public class Main {


    public static void main(String[] args) {


        User user1 = new User(1, "Shivam Shroti", "shivam@gmail.com");
        User user2 = new User(2, "John Doe", "taru@gmail.com");

        List<User> users = List.of(user1, user2);

        ManageEventServiceImpl manageEventService = new ManageEventServiceImpl();

        manageEventService.createEvent(user1, users, "Team Meeting", 1633035600000L, 1633042800000L);
        manageEventService.getEventDetails();



    }


}
