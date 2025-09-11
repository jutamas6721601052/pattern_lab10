package Strategy_Pattern;
import Data_Models.Order;
public class FixedDiscount implements DiscountStrategy{
    private DiscountStrategy discount;
    private double fixed;
    public FixedDiscount(double fixed){
     this.fixed=fixed;
     }
    public void setfixed(DiscountStrategy discount){
     this.discount=discount;
     }
     public double caculate(Order order){
        return discount.applyDiscount(order);
    }
    @Override
    public double applyDiscount(Order order) {
        return order.getTotalPrice()-fixed;
    }
    
}
