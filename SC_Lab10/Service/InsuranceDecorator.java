package Ser;
import Data_Models.*;
import Shipment.Shipment;

public class InsuranceDecorator extends ShipmentDecorator{
    InsuranceDecorator(Shipment shipment) {
        super(shipment);
        Order A=new Order();
        
    }
    
    @Override
    public String getInfo() {
        return getInfo()+"Insurance";
    }

    @Override
    public double getCost() {
        return getCost()+A.getTotalPrice();
    }
    
}
