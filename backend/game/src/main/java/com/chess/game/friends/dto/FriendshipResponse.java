package com.chess.game.friends.dto;

import com.chess.game.friends.FriendshipStatus;

public record FriendshipResponse(
    Integer id,
    Integer requesterId,
    Integer receiverId,
    FriendshipStatus status
) {}