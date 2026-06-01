package org.example.newThread2;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        ArrayList<Integer> nums2 = new ArrayList<>();
        ArrayList<Integer> nums3 = new ArrayList<>();

        Thread thread = new Thread(() -> {
            addElementList(nums2, 1);
        });

        thread.start();


        Thread thread2 = new Thread(() -> {
            addElementList(nums3, 3);
        });

        thread2.start();




        addElementList(nums, 7);


    }

    public static void addElementList(List<Integer> elements, int number) {
        System.out.println("Добавление элементов началось, добавляем числа " + number);
        for (int i = 0; i < 600_000; i++) {
            elements.add(0, number);

        }
        System.out.println("Добавление элементов завершилось, добавлено 600000 чисел " + number);
    }
}
