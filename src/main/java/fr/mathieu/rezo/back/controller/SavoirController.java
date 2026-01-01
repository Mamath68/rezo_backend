package fr.mathieu.rezo.back.controller;

import fr.mathieu.rezo.back.dto.SavoirDto;
import fr.mathieu.rezo.back.model.ERole;
import fr.mathieu.rezo.back.service.SavoirService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/savoirs")
public class SavoirController {

    private final SavoirService service;

    public SavoirController(SavoirService service) {
        this.service = service;
    }

    @GetMapping("/permanence/{id}")
    public List<SavoirDto> getByPermanence(
            @PathVariable Long id,
            @RequestParam ERole role
    ) {
        return service.getByPermanenceAndRole(id, role);
    }
}
