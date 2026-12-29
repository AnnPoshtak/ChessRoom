package com.chess.game.users.dto;

public record UserProfileResponse(
        Integer id,
        String username,
        String avatarUrl,
        UserStatsDto stats
) {}