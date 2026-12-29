package com.chess.game.friends.dto;

import java.util.List;

public record AllFriendsResponse(
    List<FriendshipResponse> friends
) {}