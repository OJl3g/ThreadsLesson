package org.example.newThread2;

import java.util.ArrayList;
import java.util.List;

public class MyThread implements Runnable {
    private List<Integer> elements;
    private int number;

    public MyThread(int number, List<Integer> elements) {
        this.number = number;
        this.elements = elements;
    }

    @Override
    public void run() {
        System.out.println("Добавление элементов началось, добавляем числа " + number);
        for (int i = 0; i < 600_000; i++) {
            elements.add(0, number);

        }
        System.out.println("Добавление элементов завершилось, добавлено 600000 чисел " + number);

    }
}
