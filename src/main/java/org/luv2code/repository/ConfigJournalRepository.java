package org.luv2code.repository;

import org.luv2code.entity.ConfigJournal;
import org.luv2code.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ConfigJournalRepository extends MongoRepository<ConfigJournal, String> {

}
