package Service;
import Shipment.Shipment;
public abstract class ShipmentDecorator implements Shipment{
    protected Shipment wrappedShipment;
    ShipmentDecorator(Shipment shipment){
        this.wrappedShipment=shipment;      
    }
}
