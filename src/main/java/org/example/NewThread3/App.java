package org.example.NewThread3;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>();
        ArrayList<Integer> nums2 = new ArrayList<>();
        ArrayList<Integer> nums3 = new ArrayList<>();

        Thread thread = new Thread(() -> {
            addElementList(nums, 1);
        });

        thread.start();

        Thread thread2 = new Thread(() -> {
            addElementList(nums2, 2);
        });

        thread2.start();

        Thread thread3 = new Thread(() -> {
            addElementList(nums3, 3);
        });

        thread3.start();
    }

    public static void addElementList(List<Integer> elements, int number) {
        for (int i = 0; i < 20; i++) {
            System.out.println("Работает поток " + number);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }
}
