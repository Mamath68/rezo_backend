package fr.mathieu.rezo.back.dto;

import fr.mathieu.rezo.back.model.ERole;

public record SavoirDto(
        String nom,
        ERole role
) {
}
