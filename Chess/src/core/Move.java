package src.core;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.jetbrains.annotations.NotNull;

@Getter
@ToString
@EqualsAndHashCode
public class Move {

    private final String movement;
    private final char symbol;
    private final String oldPos;
    private final String newPos;

    public Move(@NotNull String movement) {
        this.movement = movement;

        this.symbol = movement.charAt(0);
        this.oldPos = movement.substring(1, 3);
        this.newPos = movement.substring(3, 5);
    }
}
