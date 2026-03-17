package org.luv2code.repository;

import org.luv2code.entity.JournalEntry;
import org.luv2code.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {

    User findByUsername(String username);
}
