package Service;
import Data_Models.*;
import Shipment.Shipment;

public class InsuranceDecorator extends ShipmentDecorator{
    private Order A;
    public InsuranceDecorator(Shipment shipment) {
        super(shipment); 
        A=new Order();  
    }
    @Override
    public String getInfo() {
        return getInfo()+"Insurance";
    }

    @Override
    public double getCost() {
        return getCost()+A.getTotalPrice()*0.1;
    }
    
}
