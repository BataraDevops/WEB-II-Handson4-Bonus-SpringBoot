package com.example.springdilab.controller;

import com.example.springdilab.service.AppConfigService;
import com.example.springdilab.service.StoreInfoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.core.env.Environment;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class ConfigController {
    private final AppConfigService configService;
    private final Environment environment;
    private StoreInfoService storeInfoService;

    public ConfigController(AppConfigService configService, Environment environment,StoreInfoService storeInfoService) {
        this.configService = configService;
        this.environment = environment;
        this.storeInfoService = storeInfoService;
    }

    @GetMapping("/config")
    public Map<String, Object> showConfig() {
        Map<String, Object> config = new LinkedHashMap<>();
        config.put("activeProfiles", environment.getActiveProfiles());
        config.put("appInfo", configService.getAppInfo());
        config.put("defaultName", configService.getDefaultName());
        config.put("greetingPrefix", configService.getGreetingPrefix());
        config.put("maxRetry", configService.getMaxRetry());
        config.put("darkModeEnabled", configService.isDarkModeEnabled());
        config.put("adminEmail", configService.getAdminEmail());
        return config;
    }

    @GetMapping("/store")
    public Map<String, String> showStore() {
        Map<String, String> store = new LinkedHashMap<>();
        store.put("info", storeInfoService.getStoreInfo());
        return store;
    }
}