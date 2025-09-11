package Strategy_Pattern;
import Data_Models.Order;
public class FixedDiscount implements DiscountStrategy{
    private double fixed;
    FixedDiscount(double fixed){
     this.fixed=fixed;
     }
    @Override
    public double applyDiscount(Order order) {
        return order.getTotalPrice()-this.fixed;
    }
    
}
