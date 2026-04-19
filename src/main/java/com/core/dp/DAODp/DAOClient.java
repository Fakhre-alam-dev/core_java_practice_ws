package com.core.dp.DAODp;

public class DAOClient {
    /*
DAO (Data Access Object) is a structural design pattern that abstracts and encapsulates
all access to the data source.

Core idea:
Business logic should not know how data is stored or retrieved.

DAO sits between:

Business Layer (Service / Model)
Data Source (Database, File, API, Cache, etc.)


2. Why DAO Exists (The Problem It Solves)
❌ Without DAO (Bad Design)

SQL queries inside business logic
Database code scattered everywhere
Hard to change DB (MySQL → PostgreSQL)
Hard to test (tight coupling)


Real-Time Use Case: Banking Application

Scenario
A Banking System needs to:

-->Fetch account details
-->Save transactions
-->Change database later (Oracle → PostgreSQL)


Without DAO ❌

-->SQL sprinkled everywhere
-->High risk during DB migration
-->Difficult regression testing


With DAO ✅

Step 1: Account Entity
public class Account {
private int accountId;
private double balance;
}

Step 2: DAO Interface
public interface AccountDAO {
Account getAccount(int id);
void updateBalance(int id, double amount);
}

Step 3: DAO Implementation
public class AccountDAOImpl implements AccountDAO{
 @Override
 public Account getAccount(int id) {
 // DB logic here
 return account;
 }
 @Override
 public void updateBalance(int id, double amount)
 {        // UPDATE query
 }
 }

Step 4: Business Logic (Service)
public class BankingService {

private AccountDAO accountDAO;

public void transferMoney(int from, int to, double amount) {

Account sender = accountDAO.getAccount(from);
Account receiver = accountDAO.getAccount(to);
sender.setBalance(sender.getBalance() - amount);
receiver.setBalance(receiver.getBalance() + amount);
accountDAO.updateBalance(from, sender.getBalance());
accountDAO.updateBalance(to, receiver.getBalance());
}
}
✅ Clean
✅ Testable
✅ DB‑independent

6. DAO in Spring Boot (Real Enterprise Usage)
Spring uses DAO implicitly via Repository layer.

public interface UserRepository extends JpaRepository<User, Integer> {
}

✅ Spring Data JPA is a DAO abstraction
✅ You rarely write DAO manually today—but concept still exists

7. DAO vs Repository (Important!)

DAO                           Repository
Low-level DB access           Domain-focused
Pure abstraction              Part of DDD
Common in JDBC, Hibernate     Common in Spring Data
Table-centric                 Aggregate-centric

➡️ Repository is a modern evolution of DAO

8. DAO and SOLID Principles
✅ Single Responsibility
DAO handles only data access
✅ Dependency Inversion
Service depends on DAO interface, not concrete DB
✅ Open/Closed
Change DB implementation without touching service

9. Advantages of DAO Pattern
✅ Loose coupling
✅ Clean architecture
✅ Easier DB migration
✅ Better testability
✅ Centralized data logic
✅ Industry standard

10. Disadvantages of DAO Pattern
❌ Extra layers
❌ Overkill for very small applications
❌ Boilerplate code (without frameworks)

11. Common DAO Mistakes (Important)
❌ Business logic inside DAO
❌ Controller accessing DAO directly
❌ SQL in service layer
❌ DAO returning UI-specific data
✅ Correct Flow:
Controller → Service → DAO → DB


12. DAO vs Related Patterns


Pattern             Purpose
DAO                 Data access abstraction
MVC                 UI separation
Repository          Domain-centric DAO
Service             Business logic

13. One‑Line Interview Answer ⭐

“DAO pattern abstracts data access logic, separating persistence code from business logic,
making applications loosely coupled, testable, and database‑independent.”


14. When You Should Use DAO
✅ Enterprise applications
✅ Database-driven systems
✅ Multi‑DB support
✅ Microservices
✅ Long‑term maintainable projects

15. When You Should Avoid DAO
❌ Very small scripts
❌ One‑file utilities
❌ Quick POCs

     */
}
