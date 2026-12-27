package com.chess.game.users;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;
    private final UserStatisticsRepository statsRepository;

    public UserController(UserRepository userRepository, UserStatisticsRepository statsRepository) {
        this.userRepository = userRepository;
        this.statsRepository = statsRepository;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProfile(@PathVariable Integer id) {
        return userRepository.findById(id).map(user -> {
            UserStatistics stats = statsRepository.findByUserId(id).orElse(null);
            return ResponseEntity.ok(Map.of(
                    "id", user.getId(),
                    "email", user.getEmail(),
                    "username", user.getUsername() != null ? user.getUsername() : "",
                    "avatarUrl", user.getAvatarUrl() != null ? user.getAvatarUrl() : "",
                    "stats", stats != null ? Map.of(
                            "rating", stats.getRating(),
                            "gamesPlayed", stats.getGamesPlayed(),
                            "wins", stats.getWins(),
                            "losses", stats.getLosses(),
                            "draws", stats.getDraws()
                    ) : Map.of()
            ));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updateProfile(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        return userRepository.findById(id).map(user -> {
            if (body.containsKey("username") && !body.get("username").isBlank()) {
                user.setUsername(body.get("username").trim());
            }
            if (body.containsKey("avatarUrl")) {
                user.setAvatarUrl(body.get("avatarUrl"));
            }
            User updated = userRepository.save(user);

            return ResponseEntity.ok(Map.of(
                    "id", updated.getId(),
                    "email", updated.getEmail(),
                    "username", updated.getUsername() != null ? updated.getUsername() : "",
                    "avatarUrl", updated.getAvatarUrl() != null ? updated.getAvatarUrl() : ""
            ));
        }).orElse(ResponseEntity.notFound().build());
    }
}