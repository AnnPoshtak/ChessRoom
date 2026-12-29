package com.chess.game.users.dto;

public record UserStatsDto(
        int rating,
        int gamesPlayed,
        int wins,
        int losses,
        int draws
) {}