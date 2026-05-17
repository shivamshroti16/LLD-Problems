package ObserverPattern.Obsersvable;

import ObserverPattern.Observer.NotificationObserver;

import java.util.ArrayList;
import java.util.List;

public class IphoneObservableImpl implements StockObservable{

    public List<NotificationObserver> notificationObservers = new ArrayList<>();
    public Integer stock=0;

    @Override
    public void add(NotificationObserver notificationObserver) {
        notificationObservers.add(notificationObserver);
    }

    @Override
    public void remove(NotificationObserver notificationObserver) {
        for(NotificationObserver notificationObserver1: notificationObservers){
            if(notificationObserver1.equals(notificationObserver)){
                this.notificationObservers.remove(notificationObserver1);
            }
        }
    }

    @Override
    public void notifySubscriber() {
       update();
    }

    @Override
    public void setStockCount(int stock) {
        if(this.stock == 0 && stock > 0){
            update();
        }
        this.stock = this.stock + stock;
    }

    @Override
    public int getStockCount() {
        return this.stock;
    }

    private void update(){
        for(NotificationObserver notificationObserver: notificationObservers){
            notificationObserver.update();
        }
    }
}
