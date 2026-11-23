
package lesson6_polymorphism_abstraction;

class Payment {

    public void pay() {
        System.out.println("Processing payment...");
    }
}

class CashPayment extends Payment {

    @Override
    public void pay() {
        System.out.println("Payment made using Cash.");
    }
}

class GcashPayment extends Payment {

    @Override
    public void pay() {
        System.out.println("Payment made using GCash.");
    }
}
public class PolymorphismDemo {
   public static void main(String[] args) {

        Payment payment1 = new CashPayment();
        Payment payment2 = new GcashPayment();
        Payment payment3 = new Payment();

        payment3.pay();
        payment1.pay();
        payment2.pay();
    }
} 

