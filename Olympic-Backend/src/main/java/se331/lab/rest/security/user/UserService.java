package se331.lab.rest.security.user;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface UserService {
    Page<User> getUsers(Integer pageNo, Integer pageSize);
    Optional<User> getUserById(Long id);
    User save(User user);
    void delete(Long id);

    @Transactional
    User findByUsername(String username);
}