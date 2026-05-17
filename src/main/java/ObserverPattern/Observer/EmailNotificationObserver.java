package ObserverPattern.Observer;

import ObserverPattern.Obsersvable.StockObservable;

public class EmailNotificationObserver implements NotificationObserver{
    private String userEmail;

    private StockObservable observable;

    public EmailNotificationObserver(String userEmail,StockObservable observable){
        this.userEmail = userEmail;
        this.observable = observable;
    }

    @Override
    public void update() {
        System.out.println("Notification triggered for user: "+this.userEmail);
    }
}
