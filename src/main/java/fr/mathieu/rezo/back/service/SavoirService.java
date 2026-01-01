package fr.mathieu.rezo.back.service;

import fr.mathieu.rezo.back.dto.SavoirDto;
import fr.mathieu.rezo.back.model.ERole;
import fr.mathieu.rezo.back.repository.SavoirRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SavoirService {

    private final SavoirRepository repository;

    public SavoirService(SavoirRepository repository) {
        this.repository = repository;
    }

    public List<SavoirDto> getByPermanenceAndRole(Long permanenceId, ERole role) {
        return repository.findByPermanences_IdAndRole(permanenceId, role)
                .stream()
                .map(s -> new SavoirDto(s.getNom(), s.getRole()))
                .toList();
    }
}