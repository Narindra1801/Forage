package com.example.forage.controller;

import com.example.forage.model.Status;
import com.example.forage.model.StatusStatDTO;
import com.example.forage.services.StatusService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/status")
public class StatusController {
    
    private final StatusService statusService;

    public StatusController(StatusService statusService) {
        this.statusService = statusService;
    }

    @GetMapping
    public List<Status> getAllStatus() {
        return statusService.getAllStatus();
    }

    @GetMapping("/stat-status")
    public List<StatusStatDTO> getStatStatus() {
        return statusService.getStatusStats();
    }
}
