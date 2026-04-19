package com.codecurve.interviews;

public class ThreadDemo extends Thread{
    /*
    Multithreading is a technique where a single program runs multiple threads concurrently
    to perform tasks efficiently.

    Why multithreading is needed
    ✅ Benefits of Multithreading

    Faster programs

    Tasks run in parallel
    Better user experience
    App doesn’t freeze
    Efficient use of CPU
    Uses full power of processor
    Responsive applications

     */
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName()+"are running successfully");
    }

    public static void main(String[] args) {
        ThreadDemo th=new ThreadDemo();
        th.start();
    }
}
