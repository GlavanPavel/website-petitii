package com.petitionvoice.backend.repository;

import com.petitionvoice.backend.model.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Integer> {
}
