package Strategy_Pattern;
import Data_Models.*;
public class OrderCalculator {
    public double calculateFinalPrice(Order order,DiscountStrategy strategy){
        double total;
        total=strategy.applyDiscount(order);
        return total;
    }
}
