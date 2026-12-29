package com.chess.game.users;

import com.chess.game.users.dto.UpdateProfileRequest;
import com.chess.game.users.dto.UserProfileResponse;
import com.chess.game.users.dto.UserStatsDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserStatisticsRepository statsRepository;

    public UserService(UserRepository userRepository, UserStatisticsRepository statsRepository) {
        this.userRepository = userRepository;
        this.statsRepository = statsRepository;
    }

    @Transactional(readOnly = true)
    public Optional<UserProfileResponse> getProfile(Integer id) {
        return userRepository.findById(id).map(this::toProfileResponse);
    }

    @Transactional
    public Optional<UserProfileResponse> updateProfile(Integer id, UpdateProfileRequest request) {
        return userRepository.findById(id).map(user -> {
            if (request.username() != null && !request.username().isBlank()) {
                user.setUsername(request.username().trim());
            }
            if (request.avatarUrl() != null) {
                user.setAvatarUrl(request.avatarUrl().trim());
            }

            User updated = userRepository.save(user);
            return toProfileResponse(updated);
        });
    }

    private UserProfileResponse toProfileResponse(User user) {
        UserStatsDto statsDto = statsRepository.findByUserId(user.getId())
                .map(s -> new UserStatsDto(
                        s.getRating(),
                        s.getGamesPlayed(),
                        s.getWins(),
                        s.getLosses(),
                        s.getDraws()
                ))
                .orElse(null);

        return new UserProfileResponse(
                user.getId(),
                user.getUsername() != null ? user.getUsername() : "",
                user.getAvatarUrl() != null ? user.getAvatarUrl() : "",
                statsDto
        );
    }
}