package ObserverPattern.Obsersvable;

import ObserverPattern.Observer.NotificationObserver;

public interface StockObservable {
    public void add(NotificationObserver notificationObserver);
    public void remove(NotificationObserver notificationObserver);
    public void notifySubscriber();
    public void setStockCount(int stock);
    public int getStockCount();
}
