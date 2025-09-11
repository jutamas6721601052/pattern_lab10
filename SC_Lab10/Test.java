import java.util.ArrayList;

import javax.swing.GrayFilter;

import Data_Models.*;
import Nontification.*;
import Service.*;
import Shipment.*;
import Strategy_Pattern.*;
public class Test {
    public static void main(String[] args) {
        //setting
         ArrayList<Product> products=new ArrayList<>();
    //arrgument of Product (String id,String name,double price)
     Product milk=new Product("M001","Milk",10);
     Product beard=new Product("B001","Beard",25);
     Product bun=new Product("B002","bun",20);
     Product apple=new Product("A001","Apple",10);
     products.add(milk);
     products.add(beard);
     products.add(bun);
     products.add(apple);
        //argument of Order (String orderId,List<Product> product,String customerEmail)
     OrderCalculator orderCalculator=new OrderCalculator();
     Order order=new Order("M001",products,"jutamas.som@gmail.com");
     //argument of (OrderCalculator Order order,DiscountStrategy strategy)
     DiscountStrategy fixedDiscount=new FixedDiscount(20);
     DiscountStrategy percentageDiscount=new PercentageDiscount(10);
     double fixed=orderCalculator.calculateFinalPrice(order, fixedDiscount);
     double percent=orderCalculator.calculateFinalPrice(order, percentageDiscount);
     System.out.println(fixed);
     System.out.println(percent);
     //argument of ShipmentFactory(String type)
     //express
     ShipmentFactory standar=new ShipmentFactory();
     Shipment shipment=standar.creaShipment("STANDARD");
     System.out.println(shipment.getInfo()+":"+shipment.getCost());
     //service
     GiftWrapDecorator gift=new GiftWrapDecorator(shipment);
     InsuranceDecorator Insure=new InsuranceDecorator(shipment);
     System.out.println(gift.getInfo()+":"+gift.getCost());
     System.out.println(Insure.getInfo()+":"+Insure.getCost());
     OrderProcessor orderProcessor=new OrderProcessor();
     System.out.println("the express you choose and cost of cart is:"+fixed+gift.getCost());
     orderProcessor.processOrder(order);
    }
}
