package ru.poteha.rent.base.favorite;

import java.util.UUID;

public interface BaseFavoriteService {
    void removeBaseFavorite(UUID userId, UUID baseId);

    void addBaseFavorite(UUID userId, UUID baseId);
}
