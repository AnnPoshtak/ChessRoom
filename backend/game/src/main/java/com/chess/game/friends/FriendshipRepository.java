package com.chess.game.friends;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface FriendshipRepository extends JpaRepository<Friendship, Integer> {
    @Query("SELECT f FROM Friendship f WHERE " +
            "(f.requester.id = :id1 AND f.receiver.id = :id2) OR " +
            "(f.requester.id = :id2 AND f.receiver.id = :id1)")
    Optional<Friendship> findBetweenUsers(@Param("id1") Integer id1, @Param("id2") Integer id2);

    @Query("SELECT f FROM Friendship f WHERE " +
            "(f.requester.id = :userId OR f.receiver.id = :userId) " +
            "AND f.status = :status")
    List<Friendship> findAllByUserIdAndStatus(@Param("userId") Integer userId,
            @Param("status") FriendshipStatus status);
}