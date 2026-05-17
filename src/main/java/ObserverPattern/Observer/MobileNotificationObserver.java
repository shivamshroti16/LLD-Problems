package ObserverPattern.Observer;

import ObserverPattern.Obsersvable.StockObservable;

public class MobileNotificationObserver implements NotificationObserver{

    private StockObservable observable;
    private String mobileNumber;

    public MobileNotificationObserver(String mobileNumber,StockObservable observable){
        this.mobileNumber = mobileNumber;
        this.observable = observable;
    }
    public void update(){
        System.out.println("Notification triggered for user: "+this.mobileNumber);    }
}
