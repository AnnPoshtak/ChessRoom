package com.chess.game.friends;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.chess.game.friends.dto.AllFriendsRequest;
import com.chess.game.friends.dto.AllFriendsResponse;
import com.chess.game.friends.dto.FriendshipRequest;
import com.chess.game.friends.dto.FriendshipResponse;
import com.chess.game.friends.dto.IsFriendsRequest;
import com.chess.game.friends.dto.IsFriendsResponse;
import com.chess.game.users.User;
import com.chess.game.users.UserRepository;

@Service()
public class FriendshipService {
    private final FriendshipRepository friendshipRepository;
    private final UserRepository userRepository;

    public FriendshipService(FriendshipRepository friendshipRepository, UserRepository userRepository) {
        this.friendshipRepository = friendshipRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public IsFriendsResponse isFriends(IsFriendsRequest request) {
        boolean friends = this.friendshipRepository
                .findBetweenUsers(request.id1(), request.id2())
                .map(f -> f.getStatus() == FriendshipStatus.ACCEPTED)
                .orElse(false);
        return new IsFriendsResponse(friends);
    }

    @Transactional
    public FriendshipResponse sendRequest(FriendshipRequest request) {
        if (request.requesterId().equals(request.receiverId())) {
            throw new IllegalArgumentException("You cannot send a friend request to yourself");
        }

        if (friendshipRepository.findBetweenUsers(request.requesterId(), request.receiverId()).isPresent()) {
            throw new IllegalStateException("Friendship or request already exists");
        }

        User requester = userRepository.findById(request.requesterId())
                .orElseThrow(() -> new IllegalArgumentException("Requester not found"));
        User receiver = userRepository.findById(request.receiverId())
                .orElseThrow(() -> new IllegalArgumentException("Receiver not found"));

        Friendship friendship = new Friendship();
        friendship.setRequester(requester);
        friendship.setReceiver(receiver);
        friendship.setStatus(FriendshipStatus.PENDING);

        Friendship saved = friendshipRepository.save(friendship);
        return new FriendshipResponse(
                saved.getId(),
                saved.getRequester().getId(),
                saved.getReceiver().getId(),
                saved.getStatus());
    }

    @Transactional
    public FriendshipResponse acceptRequest(FriendshipRequest request) {
        Friendship friendship = friendshipRepository.findById(request.friendshipId())
                .orElseThrow(() -> new IllegalArgumentException("Friend request not found"));

        if (friendship.getStatus() == FriendshipStatus.ACCEPTED) {
            throw new IllegalStateException("Already friends");
        }

        friendship.setStatus(FriendshipStatus.ACCEPTED);
        Friendship saved = friendshipRepository.save(friendship);
        return new FriendshipResponse(
                saved.getId(),
                saved.getRequester().getId(),
                saved.getReceiver().getId(),
                saved.getStatus());
    }

    @Transactional
    public FriendshipResponse rejectRequest(FriendshipRequest request) {
        Friendship friendship = friendshipRepository.findById(request.friendshipId())
                .orElseThrow(() -> new IllegalArgumentException("Friend request not found"));

        if (friendship.getStatus() == FriendshipStatus.REJECTED) {
            throw new IllegalStateException("Already rejected");
        }

        friendship.setStatus(FriendshipStatus.REJECTED);
        Friendship saved = friendshipRepository.save(friendship);
        return new FriendshipResponse(
                saved.getId(),
                saved.getRequester().getId(),
                saved.getReceiver().getId(),
                saved.getStatus());
    }

    @Transactional(readOnly = true)
    public AllFriendsResponse getAllFriends(AllFriendsRequest request) {
        List<FriendshipResponse> friends = this.friendshipRepository
                .findAllByUserIdAndStatus(request.id(), request.status())
                .stream()
                .map(f -> new FriendshipResponse(
                        f.getId(),
                        f.getRequester().getId(),
                        f.getReceiver().getId(),
                        f.getStatus()))
                .toList();

        return new AllFriendsResponse(friends);
    }
}
