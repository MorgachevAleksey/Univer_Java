package com.fintech.practice6.task2;

public class Test {
    public static void main(String[] args) throws InterruptedException {
        AppSettings[] settings = new AppSettings[2];

        Thread thread1 = new Thread(() -> {
            settings[0] = AppSettings.getInstance();
            settings[0].setSetting("theme", "dark");
        });

        Thread thread2 = new Thread(() -> {
            settings[1] = AppSettings.getInstance();
            settings[1].setSetting("language", "ru");
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Один объект? " + (settings[0] == settings[1]));
        System.out.println("Тема: " + settings[0].getSetting("theme"));
        System.out.println("Язык: " + settings[1].getSetting("language"));
    }
}
