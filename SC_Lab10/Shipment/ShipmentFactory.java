package Shipment;
public class ShipmentFactory {
    public Shipment creaShipment(String type){
     if("STANDARD".equalsIgnoreCase(type)){
        return new StandardShipment();
     }else if("EXPRESS".equalsIgnoreCase(type)){
        return new ExpressShipment();
     }
     throw new IllegalArgumentException("Unknown type");
    }
}
