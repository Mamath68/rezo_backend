package fr.mathieu.rezo.back.repository;

import fr.mathieu.rezo.back.model.Permanence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PermanenceRepository extends JpaRepository<Permanence, Long> {

    List<Permanence> findByNomLocal(String nomLocal);

    List<Permanence> findAllByOrderByDateAscPermanenceDebut();

    boolean existsByNomLocalAndDate(String nomLocal, LocalDate date);

    Optional<Permanence> findByNomLocalAndDate(String nomLocal, LocalDate date);


}
