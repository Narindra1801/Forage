package com.example.forage.services;

import com.example.forage.model.Status;
import com.example.forage.model.StatusStatDTO;
import com.example.forage.repository.StatusRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StatusService {
    
    private final StatusRepository statusRepository;

    public StatusService(StatusRepository statusRepository) {
        this.statusRepository = statusRepository;
    }

    public List<Status> getAllStatus() {
        return statusRepository.findAll();
    }

    public List<StatusStatDTO> getStatusStats() {
        return statusRepository.getStatusStats();
    }
}
