package Nontification;
import java.util.ArrayList;

import Data_Models.Order;
public class OrderProcessor {
    private ArrayList<OrderObserver>observer=new ArrayList<>();
    public void register(OrderObserver observer){
     this.observer.add(observer);
    }
    public void unregister(OrderObserver observer){
     this.observer.remove(observer);
    }
    public void processOrder(Order order){
        for(OrderObserver o : observer){
        o.update(order);
        }
    }
}
