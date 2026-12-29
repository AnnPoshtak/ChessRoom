package com.chess.game.users.dto;

public record UpdateProfileRequest(
        String username,
        String avatarUrl
) {}