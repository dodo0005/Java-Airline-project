package com.example.airline;

import com.example.airline.model.Users;
import com.example.airline.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE) // <- use your real DB
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testSaveAndFindUser() {
        // Create a new user
        Users user = new Users();
        user.setFirstName("Alice");
        user.setEmail("alice@example.com");

        // Save to DB
        userRepository.save(user);

        // Retrieve from DB
        Users foundUser = userRepository.findById(user.getIdUser()).orElse(null);

        // Assertions
        assertThat(foundUser).isNotNull();
        assertThat(foundUser.getFirstName()).isEqualTo("Alice");
        assertThat(foundUser.getEmail()).isEqualTo("alice@example.com");
    }
}
