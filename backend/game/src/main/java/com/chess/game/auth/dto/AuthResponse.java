package com.chess.game.auth.dto;

import java.util.UUID;

public record AuthResponse(
    String accessToken,
    String refreshToken
) {}