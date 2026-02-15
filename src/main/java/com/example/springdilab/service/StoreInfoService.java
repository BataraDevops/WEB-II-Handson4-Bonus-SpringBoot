package com.example.springdilab.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class StoreInfoService {

    @Value("${app.store.name}")
    private String storeName;

    @Value("${app.store.open-hour}")
    private String openHour;

    @Value("${app.store.close-hour}")
    private String closeHour;

    public String getStoreInfo() {
        return String.format("Nama: %s | Buka: %s - %s",
                storeName, openHour, closeHour);
    }
}