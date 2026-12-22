package com.fintech.practice6.task2;

import java.util.HashMap;

public class AppSettings {
    private static final AppSettings instance = new AppSettings();
    private HashMap<String, String> settings = new HashMap<>();

    private AppSettings(){
    }

    public static AppSettings getInstance(){
        return instance;
    }

    public synchronized void setSetting(String key, String value){
        settings.put(key, value);
    }

    public synchronized String getSetting(String key){
        return settings.get(key);
    }
}
