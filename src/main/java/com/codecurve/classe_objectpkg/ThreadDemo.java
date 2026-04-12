package com.codecurve.classe_objectpkg;

public class ThreadDemo extends Thread{
    private String threadName;

    public ThreadDemo(String threadName){
        this.threadName=threadName;
    }

    public void  run(){
        System.out.println(threadName+": started");
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    public static void main(String[] args) throws InterruptedException {
        ThreadDemo t1=new ThreadDemo("t1");
        ThreadDemo t2=new ThreadDemo("t2");
        ThreadDemo t3=new ThreadDemo("t3");


        t1.start();
        //t1.join();


        t2.start();
        //t2.join();

        t3.start();
        //t3.join();


    }
}
