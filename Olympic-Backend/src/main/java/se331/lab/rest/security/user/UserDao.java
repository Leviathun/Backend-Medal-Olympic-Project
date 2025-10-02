package se331.lab.rest.security.user;

import org.springframework.data.domain.Page;

import java.util.Optional;

public interface UserDao {
    Page<User> getUsers(Integer pageNo, Integer pageSize);
    Optional<User> getUserById(Long id);
    User findByUsername(String username);

    User save(User user);

    void delete(Long id);
}