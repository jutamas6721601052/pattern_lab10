package Strategy_Pattern;
import Data_Models.Order;
public class PercentageDiscount implements DiscountStrategy{
   /* private double percentage;
    PercentageDiscount(double percentage){
      this.percentage=percentage;
    }
    @Override
    public double applyDiscount(Order order) {
        return order.getTotalPrice()*(this.percentage/100);
    }*/
    private double percentage;
    private DiscountStrategy discount;
    public PercentageDiscount(double percentage){
      this.percentage=percentage;
    }
    public void setfixed(DiscountStrategy discount){
     this.discount=discount;
     }

    public double caculate(Order order){
        return discount.applyDiscount(order);
    }
    @Override
    public double applyDiscount(Order order) {
        return order.getTotalPrice()*(1-percentage/100);
    }
}
