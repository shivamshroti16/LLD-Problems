package ObserverPattern;

import ObserverPattern.Obsersvable.IphoneObservableImpl;
import ObserverPattern.Obsersvable.StockObservable;
import ObserverPattern.Observer.EmailNotificationObserver;
import ObserverPattern.Observer.MobileNotificationObserver;

public class Store {
    public static void main(String args[]){

        //in this an object(Observable) maintains a list of its dependents(observers) and
        // notify them of any changes in state

        StockObservable iphoneObservableImpl = new IphoneObservableImpl();

        EmailNotificationObserver emailNotificationObserver = new EmailNotificationObserver("xyz.mail", iphoneObservableImpl);
        MobileNotificationObserver mobileNotificationObserver = new MobileNotificationObserver("7895245395",iphoneObservableImpl);

        iphoneObservableImpl.add(emailNotificationObserver);
        iphoneObservableImpl.add(mobileNotificationObserver);

        iphoneObservableImpl.setStockCount(10);

    }
}
