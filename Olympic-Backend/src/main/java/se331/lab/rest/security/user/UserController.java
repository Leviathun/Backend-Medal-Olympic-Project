package se331.lab.rest.security.user;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import se331.lab.rest.util.LabMapper;

import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class UserController {

    final UserService userService;

    @GetMapping("/user")
    public ResponseEntity<?> getUserLists(
            @RequestParam(value = "_limit", required = false) Integer perPage,
            @RequestParam(value = "_page", required = false) Integer page
    ){
        // Set default values for pagination
        perPage = (perPage == null || perPage <= 0) ? 10 : perPage;
        page = (page == null || page <= 0) ? 1 : page;

        Page<User> pageOutput;

        pageOutput = userService.getUsers(page, perPage);

        // Set the response header for total count
        HttpHeaders responseHeader = new HttpHeaders();
        responseHeader.set("X-Total-Count", String.valueOf(pageOutput.getTotalElements()));

        return new ResponseEntity<>(LabMapper.INSTANCE.getUser(pageOutput.getContent()), responseHeader, HttpStatus.OK);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<?> getUserById(@PathVariable("id") Long id) {
        try {
            Optional<User> user = userService.getUserById(id);
            return ResponseEntity.ok(LabMapper.INSTANCE.getUser(user));
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id: " + id);
        }
    }

    @PostMapping("/user/toggleRole/{id}")
    public ResponseEntity<?> toggleUserRole(@PathVariable("id") Long id) {
        Optional<User> optionalUser = userService.getUserById(id);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();

            // Toggle the user's role
            if (user.getRoles().contains(Role.ROLE_ADMIN)) {
                user.getRoles().remove(Role.ROLE_ADMIN);
                user.getRoles().add(Role.ROLE_USER);
            } else {
                user.getRoles().remove(Role.ROLE_USER);
                user.getRoles().add(Role.ROLE_ADMIN);
            }

            // Save the updated user
            userService.save(user);

            return ResponseEntity.ok(LabMapper.INSTANCE.getUser(user));
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id: " + id);
        }
    }

    @PostMapping("/user/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable("id") Long id) {
        Optional<User> optionalUser = userService.getUserById(id);
        if (optionalUser.isPresent()) {
            userService.delete(id);
            // Return a success message or status
            return ResponseEntity.ok("User deleted successfully with id: " + id);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id: " + id);
        }
    }

}