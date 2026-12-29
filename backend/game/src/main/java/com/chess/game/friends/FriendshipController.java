package com.chess.game.friends;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chess.game.friends.dto.AllFriendsRequest;
import com.chess.game.friends.dto.AllFriendsResponse;
import com.chess.game.friends.dto.FriendshipRequest;
import com.chess.game.friends.dto.FriendshipResponse;
import com.chess.game.friends.dto.IsFriendsRequest;
import com.chess.game.friends.dto.IsFriendsResponse;

@RestController
@RequestMapping("/api/friends")
public class FriendshipController {
    private final FriendshipService friendshipService;

    public FriendshipController(FriendshipService friendshipService) {
        this.friendshipService = friendshipService;
    }

    @GetMapping("/is-friends")
    public IsFriendsResponse isFriends(
            @RequestParam Integer id1,
            @RequestParam Integer id2) {
        return friendshipService.isFriends(new IsFriendsRequest(id1, id2));
    }

    @GetMapping("/friends")
    public AllFriendsResponse getAllFriends(
            @RequestParam Integer id,
            @RequestParam FriendshipStatus status) {
        return friendshipService.getAllFriends(new AllFriendsRequest(id, status));
    }

    @PostMapping("/accept")
    public FriendshipResponse acceptRequest(
            @RequestBody FriendshipRequest request) {
        return friendshipService.acceptRequest(request);
    }

    @PostMapping("/reject")
    public FriendshipResponse rejectFriendship(
            @RequestBody FriendshipRequest request) {
        return friendshipService.rejectRequest(request);
    }

    @PostMapping("/send-request")
    public FriendshipResponse sendRequest(
            @RequestBody FriendshipRequest request) {
        return friendshipService.sendRequest(request);
    }
}