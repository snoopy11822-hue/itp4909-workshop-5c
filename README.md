# ITP4909 Object Oriented Technology

## Workshop 5c

**Module Intended Learning Outcome (#3):**
On completion of the module, students are expected to be able to:

* implement UML design specifications by object-oriented programming techniques

**Lesson Intended Learning Outcome:**
On completion of this lab, students are expected to be able to:

* Implementation of UML semantics

## Part 1

You are asked to implement the following classes in the class diagram shown in Figure 1:

* Customer
* Copy
* BuyOrder
* OrderLine

Follow the following steps:-

1. Write a driver program to test the implementation of the classes that you have done in Workshop 5b and their associations.

![Figure 1: class diagram for the online book store system](figure1.png)

Figure 1: class diagram for the online book store system

Given the following skeleton of the test program :-

```java
import java.sql.Date;
import java.util.*;

public class Main {
  public static void main(String[] args) {
    Customer customer1 = new Customer("customer1@yahoo.com", "abced123", "Address 1");
    Customer customer2 = new Customer("customer2@yahoo.com", "ppowew", "Address 2");

    BuyOrder order1 = new BuyOrder(Date.valueOf("2011-03-05"));
    BuyOrder order2 = new BuyOrder(Date.valueOf("2011-04-01"));
    BuyOrder order3 = new BuyOrder(new Date(System.currentTimeMillis( )));

    Copy copy1 = new Copy(100.0);
    Copy copy2 = new Copy(200.0);
    Copy copy3 = new Copy(300.0);

    // set relationship between Customer and BuyOrder objects
    // based on the expected output - to be completed

    // create OrderLine objects - to be completed

    // print all the orders of the customer 1

    Enumeration orders = customer1.getOrders();

    // to be completed

    // print all the customers who have ordered copy1

    orders = copy1.getOrders();

    // to be completed
  }
}
```

The following is a sample output when the driver program is run.

![Sample output when the driver program is run](sample_output.png)

©VTC 2012