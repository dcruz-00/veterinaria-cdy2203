package com.duoc.veterinaria.care;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CareService {

    @Autowired
    private CareRepository careRepository;

    public List<Care> getAllCares() {
        return careRepository.findAll();
    }

    // Obtener un servicio de cuidado por ID
    public Optional<Care> getCareById(Long id) {
        return careRepository.findById(id);
    }

    // Guardar un servicio de cuidado
    public Care saveCare(Care care) {
        return careRepository.save(care);
    }

    // Eliminar un servicio de cuidado por ID
    public void deleteCare(Long id) {
        careRepository.deleteById(id);
    }
}