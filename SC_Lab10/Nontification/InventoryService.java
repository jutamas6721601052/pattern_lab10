package Nontification;
import Data_Models.Order;
public class InventoryService implements OrderObserver{
    private Order A;
    InventoryService(){
    A =new Order();
    }
    @Override
    public void update(Order order) {
        System.out.println("Inventory updated for order ["+A.orderId()+"]");
    }

    
}
