package com.chess.game.friends.dto;

public record FriendshipRequest(
    Integer friendshipId,
    Integer requesterId,
    Integer receiverId
) {}
