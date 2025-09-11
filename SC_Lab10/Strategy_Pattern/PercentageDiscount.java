package Strategy_Pattern;
import Data_Models.Order;
public class PercentageDiscount implements DiscountStrategy{
    private double percentage;
    PercentageDiscount(double percentage){
      this.percentage=percentage;
    }
    @Override
    public double applyDiscount(Order order) {
        return order.getTotalPrice()*(this.percentage/100);
    }
}
