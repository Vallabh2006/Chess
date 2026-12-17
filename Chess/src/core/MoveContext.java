package src.core;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class MoveContext {

    private final Board board;
    private final Move lastMove;
}
