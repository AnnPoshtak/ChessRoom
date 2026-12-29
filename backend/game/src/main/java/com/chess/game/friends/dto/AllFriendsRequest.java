package com.chess.game.friends.dto;

import com.chess.game.friends.FriendshipStatus;

public record AllFriendsRequest(
    Integer id,
    FriendshipStatus status
) {
    
}
