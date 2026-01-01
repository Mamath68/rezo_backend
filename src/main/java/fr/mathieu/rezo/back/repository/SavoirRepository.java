package fr.mathieu.rezo.back.repository;

import fr.mathieu.rezo.back.model.ERole;
import fr.mathieu.rezo.back.model.Savoir;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SavoirRepository extends JpaRepository<Savoir, Long> {

    List<Savoir> findByPermanences_IdAndRole(Long permanenceId, ERole role);

    Optional<Savoir> findByNomIgnoreCaseAndRole(String nom, ERole eRole);
    List<Savoir> findByRole(ERole role);

}
