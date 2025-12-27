package com.petitionvoice.backend.repository;

import com.petitionvoice.backend.model.AddedPetition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PetitionRepository extends JpaRepository<AddedPetition, Integer> {
    List<AddedPetition> findAllByCreatorId(Integer creatorId);
}