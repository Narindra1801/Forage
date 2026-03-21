package com.example.forage.services;

import com.example.forage.model.TypeDevis;
import com.example.forage.repository.TypeDevisRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TypeDevisService {
    
    private final TypeDevisRepository typeDevisRepository;

    public TypeDevisService(TypeDevisRepository typeDevisRepository) {
        this.typeDevisRepository = typeDevisRepository;
    }

    public List<TypeDevis> getAllTypeDevis() {
        return typeDevisRepository.findAll();
    }

    public void createTypeDevis(TypeDevis typeDevis) {
        typeDevisRepository.save(typeDevis);
    }
}
