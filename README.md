# Chess

A Java chess engine with an interactive command-line interface.

---

## About

This project is a chess engine implemented in Java. It began as a Discord bot built with BDFD (Bot Designer For Discord) and has been recreated in Java.

The engine supports standard chess move rules and provides a command-line interface for playing against another human.

---

## Roadmap

- [x] Core chess engine: standard starting position, all piece movement rules, castling, en passant, turn alternation, and own-capture prevention
- [x] Move parsing and history (`<piece><from><to>` input, `MoveRecord`, `MoveContext`)
- [x] Terminal board rendering
- [ ] Check / checkmate and stalemate detection
- [ ] FEN import/export and PGN support
- [ ] AI opponent
- [ ] Graphical user interface

### Spring Boot roadmap

- [ ] Spring Boot application structure
- [ ] REST API for moves and board state
- [ ] WebSocket support for real-time play
- [ ] Persistence of games

---

## Repository structure

### `Chess/`
The active Java implementation, built with Gradle.

| File | Purpose |
|------|---------|
| `Chess/src/Chess.java` | CLI entry point; interactive game loop |
| `Chess/src/core/Game.java` | Game orchestrator — turns, move history, castling/en-passant side effects |
| `Chess/src/core/Board.java` | 8×8 `Piece` grid, algebraic-notation parsing, path/attack queries |
| `Chess/src/core/Move.java` | Parses `<piece><from><to>` move strings |
| `Chess/src/core/MoveContext.java` | Context passed to piece move validation |
| `Chess/src/core/MoveRecord.java` | Immutable record of a played move |
| `Chess/src/core/Player.java` | `PlayerSide` enum (WHITE / BLACK) |
| `Chess/src/core/pieces/` | `Piece` abstract class + `King`, `Queen`, `Rook`, `Bishop`, `Knight`, `Pawn` |
| `build.gradle` | Gradle build (Java 21, Lombok, JetBrains annotations, application plugin) |
| `settings.gradle` | Project name `Chess` |

### `Bdfd-Codes/`
Legacy BDFD Discord bot command/interaction scripts that played chess against Stockfish (`stockfish.online` API). Kept for historical reference.

### `Media/`
Chess piece sprite assets, split into `upper/`, `lower/`, `black/`, `white/`, and `extra/` directories to avoid Windows case-insensitive filename collisions.

---

## Getting started

### Prerequisites
- JDK 21 (configured via the Gradle toolchain)

### Build
```bash
./gradlew build
```

### Run
```bash
./gradlew run
```

---

## How to play

When the game starts you'll see the board printed with `.` for empty squares and piece symbols (`KQBRNP` for White, `kqbrnp` for Black). Enter a move in this format:

```
<piece><from><to>
```

Examples:

- `Pe2e4` — pawn from e2 to e4
- `Ng1f3` — knight from g1 to f3

Castle by moving the king two squares (e.g. `Ke1g1` kingside, `Ke1c1` queenside).

Type `quit` (or press Ctrl-D / send an empty line) to exit.

Rules enforced:
- White moves first, turns alternate
- You may not move the opponent's pieces
- You may not capture your own pieces
- Pawns may capture diagonally (including en passant)
- Kings may castle two squares (rook moves automatically)

---

## Acknowledgments

- Legacy BDFD Discord bot scripts in `Bdfd-Codes/`, built with the Stockfish online API
- [Lombok](https://projectlombok.org/) and [JetBrains annotations](https://www.jetbrains.com/) for reducing boilerplate
- Piece sprites in `Media/`
