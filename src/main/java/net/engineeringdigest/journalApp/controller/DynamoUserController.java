package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.DynamoUser;
import net.engineeringdigest.journalApp.service.DynamoUserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/dynamo/users")
public class DynamoUserController {

    private final DynamoUserService userService;

    public DynamoUserController(DynamoUserService userService) {
        this.userService = userService;
    }

    // Register user
    @PostMapping
    public ResponseEntity<String> registerUser(
            @RequestBody DynamoUser user) {

        userService.registerUser(user);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("User registered successfully!");
    }

    // Get user
    @GetMapping("/{userId}")
    public ResponseEntity<?> getUser(@PathVariable String userId) {

        DynamoUser user = userService.getUser(userId);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        // Never expose the stored password hash
        return ResponseEntity.ok(
                Map.of(
                        "userId", user.getUserId(),
                        "username", user.getUsername()
                )
        );
    }

    // Delete user
    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUser(
            @PathVariable String userId) {

        userService.deleteUser(userId);

        return ResponseEntity.ok("User deleted successfully!");
    }
}