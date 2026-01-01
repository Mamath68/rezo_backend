package fr.mathieu.rezo.back.service;

import fr.mathieu.rezo.back.dto.PermanenceDto;
import fr.mathieu.rezo.back.dto.SavoirDto;
import fr.mathieu.rezo.back.model.Permanence;
import fr.mathieu.rezo.back.repository.PermanenceRepository;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PermanenceService {

    private final PermanenceRepository repository;

    public PermanenceService(PermanenceRepository repository) {
        this.repository = repository;
    }

    public List<PermanenceDto> getAll() {
        return repository.findAllByOrderByDateAscPermanenceDebut()
                .stream()
                .map(this::toDto)
                .toList();
    }

    public PermanenceDto getById(Long id) {
        Permanence p = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Permanence not found"));

        return toDto(p);
    }

    private PermanenceDto toDto(Permanence p) {
        return new PermanenceDto(
                p.getId(),
                p.getAddress(),
                p.getNomLocal(),
                p.getShortLocal(),
                p.getContact(),
                p.getPhoneContact(),
                p.getDate().format(DateTimeFormatter.ISO_DATE),
                p.getPermanenceDebut().format(DateTimeFormatter.ofPattern("HH:mm")),
                p.getPermanenceFin().format(DateTimeFormatter.ofPattern("HH:mm")),
                p.getSavoirs().stream()
                        .map(s -> new SavoirDto(s.getNom(), s.getRole()))
                        .toList()
        );
    }
}
