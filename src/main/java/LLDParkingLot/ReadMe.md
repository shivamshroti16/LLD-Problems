This is the LLD Design for parking lot.


Requirements:
1. How many entrances. 2 
2. Different type of spots(Two wheeler, Four wheeler).
3. Hourly based charges or minute based charges. 
4. Parking spot should be nearest to entrance or exist.
5. How many floors are there.


Objects: 
1. Vehicle(number, typeof-vehicle(enum), entryTime, exitTime)
2. parkingSpot(id, status, typeOfParking(enum))
3. Gate(typeEnum)
4. Ticket( time, spot)
5. EntryGate(Find parking spot, give ticket, updateParkingSpotStatus)
6. ExitGate( calculate price, payment, updateParkingSpotStatus)