package com.dp.strategydp;

interface PaymentStrategy{
    void doPayment(double amount);
}

class CreditCardPayment implements PaymentStrategy{

    @Override
    public void doPayment(double amount) {
        System.out.println("Payment has done using Credit card"+amount);
    }
}

class UPIPayment implements PaymentStrategy{

    @Override
    public void doPayment(double amount) {
        System.out.println("Payment has done using UPI Payment"+amount);
    }
}

class Paypal implements PaymentStrategy{

    @Override
    public void doPayment(double amount) {
        System.out.println("Payment has done using Paypal"+amount);
    }
}

class PaymentService{
    public PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    void pay(double amount){
        paymentStrategy.doPayment(amount);
    }


}

public class StrategyClient {
    public static void main(String[] args) {

        PaymentService paymentService=new PaymentService();
        paymentService.setPaymentStrategy(new UPIPayment());
        paymentService.pay(10000);

    }

    /*
    The Strategy Design Pattern is used in development when you want to define multiple ways (algorithms/behaviors)
    to perform a task and switch between them at runtime—without changing the client code.
    Think of it as:

   “Same goal, different ways to achieve it — chosen dynamically.”

   What Problem Strategy Solves
   Without Strategy, code usually looks like this:


if (type.equals("CREDIT_CARD")) {
    payWithCard();
} else if (type.equals("UPI")) {
    payWithUpi();
} else if (type.equals("NET_BANKING")) {
    payWithNetBanking();
}

❌ Problems:

Too many if-else / switch blocks
Hard to add new behavior
Violates Open–Closed Principle
Difficult to test

✅ Strategy pattern fixes this

//use interface base
public class PaymentContext {

    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void pay(double amount) {
        paymentStrategy.pay(amount);
    }
}


public class Client {
    public static void main(String[] args) {

        PaymentContext context = new PaymentContext();

        context.setPaymentStrategy(new UpiPayment());
        context.pay(1000);

        context.setPaymentStrategy(new CardPayment());
        context.pay(2000);
    }
}

6️⃣ Strategy vs Factory (Important Difference)


Factory Pattern                   Strategy Pattern
Creates objects                   Changes behavior
Focus on object creation          Focus on algorithm selection
Uses new internally               Uses composition
Example: VehicleFactory           Example: PaymentStrategy

File Export / Data Transformation
Multiple output formats:

PDF
Excel
CSV
JSON

ExportStrategy exporter = new PdfExporter();
exporter.export(data);
✅ Used in:

Reporting systems
BI tools
Admin dashboards



Authentication & Authorization
Different authentication strategies:

JWT
OAuth
LDAP
Basic Auth

JavaAuthStrategy auth = new JwtAuth();
auth.authenticate(request);
✅ Used in:

Spring Security
API Gateways
SaaS platforms
     */
}
