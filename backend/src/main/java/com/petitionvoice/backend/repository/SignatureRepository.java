package com.petitionvoice.backend.repository;

import com.petitionvoice.backend.model.SignedPetition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SignatureRepository extends JpaRepository<SignedPetition, Integer> {
    boolean existsByAddedPetitionIdAndEmail(Integer petitionId, String email);
    List<SignedPetition> findAllByAddedPetitionId(Integer petitionId);
    List<SignedPetition> findAllByEmail(String email);
}