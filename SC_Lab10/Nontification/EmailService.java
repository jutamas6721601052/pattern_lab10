package Nontification;

import Data_Models.Order;

public class EmailService implements OrderObserver{
    private Order A;
    EmailService(){
     A=new Order();
    }
    @Override
    public void update(Order order) {
        System.out.println("Confirmation email sent to ["+A.customerEmail()+"]");
    }
    
}
