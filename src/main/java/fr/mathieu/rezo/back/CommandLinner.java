package fr.mathieu.rezo.back;

import fr.mathieu.rezo.back.model.ERole;
import fr.mathieu.rezo.back.model.Permanence;
import fr.mathieu.rezo.back.model.Savoir;
import fr.mathieu.rezo.back.repository.PermanenceRepository;
import fr.mathieu.rezo.back.repository.SavoirRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Configuration
public class CommandLinner {

    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    @Bean
    public CommandLineRunner initData(PermanenceRepository permRepo, SavoirRepository savoirRepo) {
        return _ -> {

            createPermanencesIfNotExist(permRepo, "88 Briand", "88 avenue Briand", List.of(
                    "2025-06-03", "2025-06-10", "2025-06-17", "2025-06-24"
            ), "14:00:00", "17:00:00", "88", "Elodie", "+33610494003");

            createPermanencesIfNotExist(permRepo, "Collectivité Européenne D'alsace", "61 rue de Pfastatt", List.of(
                    "2025-06-16", "2025-06-30"
            ), "09:00:00", "11:00:00", "cea", "Tina", "+33648137046");

            createPermanencesIfNotExist(permRepo, "CSC Porte du Miroir", "3 rue saint Michel", List.of(
                    "2025-06-05", "2025-06-12", "2025-06-19", "2025-06-26"
            ), "19:00:00", "20:30:00", "miroir", "Sandrine", "+33625853376");

            createPermanencesIfNotExist(permRepo, "CSC Drouot-Barbanègre", "67 rue de Sausheim", List.of(
                    "2025-06-02", "2025-06-09", "2025-06-16", "2025-06-23", "2025-06-30"
            ), "14:30:00", "16:30:00", "boat", "Sandrine", "+33625853376");

            createPermanencesIfNotExist(permRepo, "Maison des Association Bourtzwiller", "62 rue de Soultz", List.of("2025-06-03", "2025-06-10", "2025-06-17", "2025-06-24"), "10:00:00", "12:00:00", "mda", "Sandrine", "+33625853376");

            createPermanencesIfNotExist(permRepo, "Collectif \"Quart lieu\"", "2 rue Jean Grimont", List.of(
                    "2025-06-05", "2025-06-12", "2025-06-19", "2025-06-26"
            ), "09:00:00", "12:00:00", "grimz", "Elodie", "+33610494003");

            createPermanencesIfNotExist(permRepo, "Restos du Coeur", "36 rue Jean Jaurès", List.of(
                    "2025-06-06", "2025-06-13", "2025-06-20", "2025-06-27"
            ), "10:00:00", "12:00:00", "rdc", "Sandrine", "+33625853376");

            createSavoirsIfNotExist(savoirRepo, List.of("Informatique", "Patchwork", "Maquillage", "Tricot", "Couture", "Comptabilité", "Peinture", "Français (FLE)", "Français (FLE) Niveau Avancé", "Arabe", "Jeux de Société", "Ecologie", "Boxe", "Basket", "Crochet", "Bricolage", "Excel", "Football"), ERole.OFFRE);

            createSavoirsIfNotExist(savoirRepo, List.of("Allemand", "Arabe", "Dessin", "Anglais", "Jardinage", "Cuisine Indienne", "Créer son auto-entreprise", "Prendre la parole à l'oral", "Danse", "Piano", "Site internet", "Tricot"), ERole.DEMANDE);
        };

    }

    private void createSavoirsIfNotExist(
            SavoirRepository repo,
            List<String> noms,
            ERole role
    ) {
        noms.forEach(nom -> {
            if (repo.findByNomIgnoreCaseAndRole(nom, role).isEmpty()) {
                repo.save(new Savoir(nom, role));
                System.out.printf("✅ Savoir %s (%s) créé%n", nom, role);
            }
        });
    }


    private void createPermanencesIfNotExist(
            PermanenceRepository repo,
            String nomLocal,
            String adresse,
            List<String> dates,
            String heureDebut,
            String heureFin,
            String shortLocal,
            String contact,
            String phoneContact
    ) {
        dates.forEach(dateStr -> {
            LocalDate date = LocalDate.parse(dateStr);

            if (!repo.existsByNomLocalAndDate(nomLocal, date)) {
                Permanence p = new Permanence(
                        adresse,
                        nomLocal,
                        date,
                        LocalTime.parse(heureDebut),
                        LocalTime.parse(heureFin),
                        shortLocal,
                        contact,
                        phoneContact
                );
                repo.save(p);
                System.out.printf("✅ Permanence ajoutée : %s (%s)%n", nomLocal, date);
            } else {
                System.out.printf("ℹ️ Permanence déjà existante : %s (%s)%n", nomLocal, date);
            }
        });
    }
}
