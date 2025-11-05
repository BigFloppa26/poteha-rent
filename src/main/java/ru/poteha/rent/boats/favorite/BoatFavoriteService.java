package ru.poteha.rent.boats.favorite;

import java.util.UUID;

public interface BoatFavoriteService {
    void removeBoatFavorite(UUID boatId, UUID userId);

    void addBoatFavorite(UUID boatId, UUID userId);
}
