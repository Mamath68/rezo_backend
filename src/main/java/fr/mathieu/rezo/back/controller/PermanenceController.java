package fr.mathieu.rezo.back.controller;

import fr.mathieu.rezo.back.dto.PermanenceDto;
import fr.mathieu.rezo.back.service.PermanenceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/permanences")
public class PermanenceController {

    private final PermanenceService service;

    public PermanenceController(PermanenceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<PermanenceDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PermanenceDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }
}