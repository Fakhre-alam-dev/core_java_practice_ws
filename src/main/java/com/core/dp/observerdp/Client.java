package com.core.dp.observerdp;

import java.util.ArrayList;
import java.util.List;

interface Observer{
    void update(double price);
}

class EmailObserver implements  Observer{

    @Override
    public void update(double price) {
        System.out.println("Email: Stock price changed to " + price);

    }
}


class SmsObserver implements  Observer{

    @Override
    public void update(double price) {
        System.out.println("SMS: Stock price changed to " + price);
    }
}



interface Subject {
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers();
}

class Stock implements Subject {
private List<Observer> observers = new ArrayList<>();
private double price;

public void setPrice(double price) {
    this.price = price;
    notifyObservers();
}

@Override
public void registerObserver(Observer observer) {
    observers.add(observer);
}

@Override
public void removeObserver(Observer observer) {
    observers.remove(observer);
}

@Override
public void notifyObservers() {
    for (Observer obs : observers) {
        obs.update(price);
    }
}



public class Client {

}
}
