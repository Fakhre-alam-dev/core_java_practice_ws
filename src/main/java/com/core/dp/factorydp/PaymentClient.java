package com.core.dp.factorydp;

interface Payment{
    void pay(double amount);
}


class CreditCardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card");
    }
}


class UpiPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI");
    }
}

class PaymentFactory{
    public static Payment getPaymentMethod(String method){
        if(method==null){
            return new UpiPayment();
        }
        if(method.equalsIgnoreCase("credit card")){
            return new CreditCardPayment();
        } else if (method.equalsIgnoreCase("UPI Payment")) {
            return new UpiPayment();
        }
        throw new IllegalArgumentException("Unknown Payment method");
    }
}



public class PaymentClient {

    /*
    ✅ Easily add Net Banking, Wallet, Crypto later
    ✅ Checkout code remains untouched
     */


    public static void main(String[] args) {
        Payment creditCard = PaymentFactory.getPaymentMethod(null);
        creditCard.pay(8999);

        /*
The Factory Design Pattern is used in development when you want to create objects
without exposing the creation logic to the client and refer to newly created objects using a common interface.

1. When Object Creation Logic Is Complex

Use Factory when:
-->Object creation involves multiple steps
-->Creation logic depends on conditions or configurations
-->You want to centralize object creation

Example

if (type.equals("PDF")){
  return new PDFReport();
 }
  else if (type.equals("EXCEL")){
    return new ExcelReport();
   }


➡️ This logic belongs in a Factory, not scattered across the codebase.
✅ Used in

-->Reporting modules
-->Document generators
-->Payment methods

2. When Code Depends on Interfaces, Not Concrete Classes
Factory supports Dependency Inversion Principle (SOLID).

Example:

Notification notification = NotificationFactory.create("EMAIL");
notification.send();

Client code:
-->Does NOT know EmailNotification
-->Only knows Notification interface

✅ Used in

Clean architecture
Microservices
Domain-driven design (DDD)


3. When You Want to Add New Types Easily (Open–Closed Principle)
Factory allows you to:

Add new classes
Without modifying existing client code

Example
Adding SMSNotification:

Just update Factory
No change in business logic

✅ Used in

-->Plugin-based systems
-->Feature extensibility
-->Large enterprise applications


4. When Object Type Is Known Only at Runtime
Factory is used when:

Object type depends on user input
Config files
Database values
API responses

Example
String paymentType = config.get("payment");
Payment payment = PaymentFactory.create(paymentType);
payment.pay();

✅ Used in

-->Payment gateways
-->Authentication providers
-->Cloud services selection


5. When There Are Many Similar Classes
If you have many classes with:

Similar behavior
Same interface
Different implementation

Example
Shape── Triangle`` ├── Circle ├── Rectangle
Factory decides which shape to create.
✅ Used in

Graphics libraries
Game engines
CAD tools


6. When Frameworks and Libraries Create Objects for You
Factories are heavily used in frameworks so developers don’t manually create objects.
Examples

Spring Framework
ApplicationContext context = new AnnotationConfigApplicationContext();
MyService service = context.getBean(MyService.class);
(Spring acts as a Factory)


Hibernate
JavaSessionFactory sessionFactory;


✅ Used in

Dependency Injection containers
ORM frameworks
Logging frameworks


7. In Testing and Mocking
Factory helps inject:

Mock objects
-->Stubs
-->Fake implementations

Example
PaymentService service =    PaymentFactory.create(isTest ? "MOCK" : "REAL");
✅ Used in

-->Unit testing
-->CI pipelines
-->Test automation


8. Real-World Development Use Cases

Domain                               Factory Usage
Banking                              Loan, Account, Payment factories
E-commerce                           Payment, Discount, Shipping
Mobile Apps                          Platform-specific services
Backend APIs                         Serializer/Parser factories
Games                                Enemy, Weapon, Level factories

Simple Rule to Remember
✅ Use Factory Pattern when:

“I need to create objects, but I don’t want to hard‑code which class is created.”


Factory Pattern vs New Keyword
❌ Without Factory:
Car car = new ElectricCar();

✅ With Factory:
Car car = CarFactory.create("ELECTRIC");
➡️ More flexible, testable, maintainable.

When NOT to Use Factory
Avoid Factory when:

-->There is only one class
-->Object creation is simple
-->Over-engineering small projects



         */

    }
}
