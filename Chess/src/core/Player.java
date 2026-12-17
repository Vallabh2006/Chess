package src.core;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class Player {

    public enum PlayerSide {
        WHITE,
        BLACK
    }

    private final PlayerSide playerSide;
}
