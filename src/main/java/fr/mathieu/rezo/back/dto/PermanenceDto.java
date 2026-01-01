package fr.mathieu.rezo.back.dto;

import java.util.List;

public record PermanenceDto(
        Long id,
        String address,
        String nomLocal,
        String shortLocal,
        String contact,
        String phoneContact,
        String date,
        String permanenceDebut,
        String permanenceFin,
        List<SavoirDto> savoirs
) {
}
