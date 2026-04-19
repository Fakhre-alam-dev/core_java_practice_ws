package com.codecurve.interviews;

public class RunnableThreadDemo implements Runnable{
    @Override
    public void run() {
        System.out.println("Task is running");
    }
    /*
    Runnable is a task that a thread runs, but it does NOT return any result.

    Key ideas:
    ✅ Defines what work to do
    ✅ Does not return anything
    ✅ Does not throw checked exceptions
     */

    public static void main(String[] args) {

        Thread t = new Thread(new RunnableThreadDemo());
        t.start();

    }
}
