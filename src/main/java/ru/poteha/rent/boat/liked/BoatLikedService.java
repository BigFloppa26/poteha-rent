package ru.poteha.rent.boat.liked;

import java.util.UUID;

public interface BoatLikedService {
    void putBoatLike(UUID userId, UUID boatId);

    void putBaseLike(UUID userId, UUID baseId);

    void removeBoatLike(UUID userId, UUID boatId);

    void removeBaseLike(UUID userId, UUID baseId);
}
