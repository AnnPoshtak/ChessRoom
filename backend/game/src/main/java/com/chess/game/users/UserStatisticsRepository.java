package com.chess.game.users;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserStatisticsRepository extends JpaRepository<UserStatistics, Integer> {
    Optional<UserStatistics> findByUserId(Integer userId);
}