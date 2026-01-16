package com.ecole.transport.controller;

import com.ecole.transport.service.BusMonitoringService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/bus")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Autorise la page HTML à lire les données
public class BusController {

    private final BusMonitoringService monitoringService;

    @GetMapping("/live")
    public Map<String, Double> getBusPosition() {
        Map<String, Double> position = new HashMap<>();
        position.put("lat", monitoringService.getLastLat());
        position.put("lon", monitoringService.getLastLon());
        return position;
    }
}