Let’s say we want to design a Calendar Scheduling System — something like what Microsoft Outlook or Google Calendar does.

The system should allow users to:

Requirements: 

1. Create and manage events.

2. Invite other users to events.

3. Check availability for a group of people and suggest meeting times.

4. Handle overlapping meetings correctly.

5. Support recurring events.

6. We have to check for important attendies as well.

You don’t have to worry about notifications or UI — focus on backend design.

Entities:
1. User ( id, name, email, )
2. Event
3. Calendar

Low level Flow: 

User -> CreateEvent -> UserAddanotherUser -> UserCreateEvent -> UserCheckAvailability -> Usercansuggestmettingtimeorchangetime

AnotherUsers -> Accept/RejectEvent


