package com.sms.sms_backend.core.controller;

import com.sms.sms_backend.core.service.AppStateService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/storage")
public class AppStateController {

    private final AppStateService appStateService;

    public AppStateController(AppStateService appStateService) {
        this.appStateService = appStateService;
    }

    @GetMapping
    public Map<String, Object> loadAll() {
        return appStateService.loadAll();
    }

    @GetMapping("/{key}")
    public Object load(@PathVariable String key) {
        return appStateService.load(key);
    }

    @PutMapping("/{key}")
    public void save(@PathVariable String key, @RequestBody Object value) {
        appStateService.save(key, value);
    }

    @DeleteMapping("/{key}")
    public void delete(@PathVariable String key) {
        appStateService.delete(key);
    }
}
