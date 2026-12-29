package com.chess.game.friends.dto;
import jakarta.validation.constraints.NotNull;

public record IsFriendsRequest(
    @NotNull Integer id1,
    @NotNull Integer id2
) {}
