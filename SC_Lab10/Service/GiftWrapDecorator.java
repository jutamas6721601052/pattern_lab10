package Service;

import Shipment.Shipment;

public class GiftWrapDecorator extends ShipmentDecorator{

    public GiftWrapDecorator(Shipment shipment) {
        super(shipment);
    }

    @Override
    public String getInfo() {
        return getInfo()+"Gift Wrapped";
    }

    @Override
    public double getCost() {
       return getCost()+50;
    }

    
    
}
