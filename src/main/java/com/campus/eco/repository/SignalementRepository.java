package com.campus.eco.repository;

import com.campus.eco.model.Signalement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository Spring Data JPA.
 * Spring genere automatiquement toutes les requetes SQL — rien a ecrire !
 *
 * Methodes disponibles gratuitement :
 *   - findAll()        → SELECT * FROM signalements
 *   - findById(id)     → SELECT * WHERE id = ?
 *   - save(obj)        → INSERT ou UPDATE automatique
 *   - deleteById(id)   → DELETE WHERE id = ?
 *   - count()          → SELECT COUNT(*)
 */
@Repository
public interface SignalementRepository extends JpaRepository<Signalement, Long> {

    // Recherche par statut (ex: findByStatut("En cours"))
    // Spring genere le SQL automatiquement depuis le nom de la methode !
    List<Signalement> findByStatut(String statut);

    // Trier par date decroissante (les plus recents en premier)
    List<Signalement> findAllByOrderByDateDesc();
}
