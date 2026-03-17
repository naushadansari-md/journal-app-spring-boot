package org.luv2code.service;

import org.luv2code.entity.JournalEntry;
import org.luv2code.entity.User;

import java.util.List;

public interface UserService {

    void createUser(User user);

    void createNewUser(User user);

    void createAdmin(User user);

    List<User> getAllUser();

    User getUser(String id);

    boolean deleteUser(String id);

    User updateUser(User user);

    User findByUsername(String username);

}
