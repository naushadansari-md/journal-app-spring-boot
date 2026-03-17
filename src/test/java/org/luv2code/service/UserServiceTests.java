package org.luv2code.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.luv2code.entity.User;
import org.luv2code.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceTests {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testAdd() {
        assertEquals(5, 2 + 3);
    }

    @ParameterizedTest
    @CsvSource({
            "Ali",
            "Kajal"
    })
    void testFindByUsername(String name) {
        User user = userRepository.findByUsername(name);
        assertNotNull(userRepository.findByUsername(name));
        assertTrue(!user.getJournalEntries().isEmpty());
    }

   /* @ParameterizedTest
    @CsvSource({"id"})

    void testDeleteUser(String id) {
    userRepository.deleteById(id);
    }*/

}
