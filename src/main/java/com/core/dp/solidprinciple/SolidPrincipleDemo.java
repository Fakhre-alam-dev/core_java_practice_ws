package com.core.dp.solidprinciple;

public class SolidPrincipleDemo {
    public static void main(String[] args) {
        /*
What is SOLID?
SOLID is a set of 5 design principles in object‑oriented programming that help you write:

✅ Easy‑to‑understand code
✅ Easy‑to‑maintain code
✅ Easy‑to‑extend code
✅ Less buggy code

Think of SOLID as rules for clean architecture, not syntax.

SOLID =
Letter                 Principle
--------------------------------
S                      Single Responsibility Principle
O                      Open/Closed Principle
L                      Liskov Substitution Principle
I                      Interface Segregation Principle
D                      Dependency Inversion Principle


1️⃣ Single Responsibility Principle (SRP)
📌 Definition (Technical)

A class should have only one reason to change.

❌ Bad Real‑Life Example
A restaurant waiter who:

takes orders
cooks food
cleans tables
manages billing

❌ Too many responsibilities → chaos.

✅ Good Real‑Life Example

Waiter → takes orders
Chef → cooks
Cleaner → cleans
Accountant → billing

Each has one responsibility.

❌ Bad Code Example
class UserService {
    void createUser() { }
    void sendEmail() { }
    void saveToDatabase() { }
    }
Why bad?

User creation logic
Email logic
Database logic
➡ 3 reasons to change


✅ Good Code Example (SRP applied)
class UserService {
    void createUser() { }
    }

class EmailService {
        void sendEmail() { }
        }

class UserRepository {
void save() { }
}
✅ Each class has one responsibility

🔑 Benefit

Easier debugging
Easier testing
Clean code
------------------------------------------------------------------------------------

2️⃣ Open/Closed Principle (OCP)
📌 Definition (Technical)

Software entities should be open for extension but closed for modification.


🧠 Layman Explanation
You should be able to add new features
❌ WITHOUT breaking existing code.
Like adding a new room to a house
—not breaking walls.

❌ Bad Real‑Life Example
Every time a new payment method launches, the cashier machine must be rewired.

✅ Good Real‑Life Example
Cashier machine has slots:

plug card machine
plug UPI
plug cash drawer

No redesign needed.

❌ Bad Code Example
class PaymentService {
void pay(String type) {
    if (type.equals("CARD")) { }
      else if (type.equals("UPI")) { }
          }
              }
Adding CRYPTO → modify code ❌

✅ Good Code Example (OCP)
interface Payment {    void pay();}
class CardPayment implements Payment {    public void pay() { }}
class UPIPayment implements Payment {    public void pay() { }}

Now:

Just add new class
No existing code touched ✅


🔑 Benefit

Safe code changes
No regression bugs
--------------------------------------------------------------------------------------------------------------------

3️⃣ Liskov Substitution Principle (LSP)
📌 Definition (Technical)

Subclasses must be replaceable for their base class without breaking behavior.


🧠 Layman Explanation
If something is a type of something, it must behave like it.
Example:

If you say Bike is a Vehicle,
then Bike must follow Vehicle rules.

❌ Bad Code Example
class Bird {
void fly() { }
}

class Penguin extends Bird {
void fly() {   throw new UnsupportedOperationException();
    }
    }
Penguin is a bird
But penguin can’t fly ❌
Breaks LSP.


✅ Good Code Example
interface Bird { }

interface FlyingBird extends Bird {
void fly();
}

class Sparrow implements FlyingBird {
public void fly() { }
}

class Penguin implements Bird { }
✅ No incorrect behavior

🔑 Benefit

Reliable inheritance
No surprises at runtime

---------------------------------------------------------------------------------------------------------
4️⃣ Interface Segregation Principle (ISP)
📌 Definition (Technical)

Clients should not be forced to depend on interfaces they do not use.

❌ Bad Code Example
interface Worker {
void work();
void eat();
}

class Robot implements Worker {
public void work() { }
public void eat() {
       // Robot doesn't eat ❌
       }
    }

✅ Good Code Example
interface Workable {
void work();
}

interface Eatable {
void eat();
}

class Human implements Workable, Eatable {

 }

class Robot implements Workable {

}
✅ Clean separation

🔑 Benefit

Flexible interfaces
Cleaner implementations

------------------------------------------------------------------------------------------------------------------------
5️⃣ Dependency Inversion Principle (DIP)
📌 Definition (Technical)

High‑level modules should not depend on low‑level modules.
Both should depend on abstractions.


❌ Bad Code Example
class Car {    Engine engine = new Engine();}

Car depends on concrete Engine

✅ Good Code Example
interface Engine {
void start();
}

class DieselEngine implements Engine {
public void start() { }
}

class Car {
Engine engine;
Car(Engine engine) {
this.engine = engine;
}
}
✅ Loose coupling

🔑 Benefit

Easy testing (mocking)
Replace components easily


✅ Summary in One Line Each


Principle                 Meaning
SRP                       One class → one job
OCP                       Add new features without changing old code
LSP                       Child class must behave like parent
ISP                       Don’t force unused methods
DIP                       Depend on interfaces, not implementations

🎯 Real‑World Combined Example
E‑commerce Application

SRP → OrderService, PaymentService, EmailService
OCP → Add new payment methods easily
LSP → All payment methods work the same way
ISP → Separate shipping, billing interfaces
DIP → Controller depends on interfaces, not implementations
         */
    }
}
