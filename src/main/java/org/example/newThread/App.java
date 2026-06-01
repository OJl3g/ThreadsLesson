package org.example.newThread;

public class App {
    public static void main(String[] args) {


        PrintMessage2Task printMessage2Task = new PrintMessage2Task();
        Thread thread = new Thread(printMessage2Task);
        thread.start();

        PrintMessage3Task printMessage3Task = new PrintMessage3Task();
        Thread thread1 = new Thread(printMessage3Task);
        thread1.start();

        printMessage();
    }

    public static void printMessage() {
        for (int i = 0; i < 20; i++) {
            System.out.println("flow is work " + Thread.currentThread().getName());
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }


}
