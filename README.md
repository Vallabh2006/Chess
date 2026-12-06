# Chess Bot

---

## Introduction

The scripts in [`Bdfd-Codes/`](Bdfd-Codes/) are from an old Discord bot I built using **BDFD (Bot Designer For Discord)** before I even learned C, Python or any other language.
 - There were **no loops** (`for` or `while`) available, so board rendering, FEN parsing, and move ray checks had to be written out manually.
 - 65k character limit per command.
 - No AI was originally used when creating these scripts.
 - I wasnt a very bright programmer (still isnt)
 - I plan to recreate this project in Java.

---

## Repository Structure

### `Bdfd-Codes/`
BDFD command and interaction scripts for playing chess against Stockfish (`stockfish.online` API):

- [`variables.json`](Bdfd-Codes/variables.json) / [`variables.txt`](Bdfd-Codes/variables.txt) - Default BDFD user variables (`piece-position`, `turn`, `Chess Layout`, `Initial`, `Initial Position`, `Initial_Piece`, `Final`, `ChessPlayers`).
- [`chess-play.txt`](Bdfd-Codes/chess-play.txt) - `/chess-play layout=` command; initializes a game, loads an optional saved layout (`1`–`4`), renders the 8×8 emoji board, and attaches `Initial Move` select menus (`A1`–`H8`).
- [`chess-create.txt`](Bdfd-Codes/chess-create.txt) - `/chess-create fen=` command; parses a FEN string rank-by-rank into a board embed.
- [`layout-save.txt`](Bdfd-Codes/layout-save.txt) & [`layout-oninteraction.txt`](Bdfd-Codes/layout-oninteraction.txt) - `/layout` modal and interaction handlers for saving custom FEN positions into the 4 `Chess Layout` slots.
- [`initial-move-oninteraction.txt`](Bdfd-Codes/initial-move-oninteraction.txt) - Handles selecting the piece to move (`Initial` phase) and reverting via the `Go Back` button.
- [`final-move-oninteraction.txt`](Bdfd-Codes/final-move-oninteraction.txt) - Applies White's move (`Final` phase), converts the board to FEN, queries Stockfish for Black's reply, and renders the updated board.
- [`chess-final-broken-limits.txt`](Bdfd-Codes/chess-final-broken-limits.txt) - Experimental `final-move` handler with unrolled Knight/Bishop validation that exceeded BDFD's script/function limits.

### `Media/`
Chess piece sprite assets (split into `upper/` and `lower/` to avoid Windows case-insensitive filename collisions):

- `Media/upper/` - 12 uppercase-named PNGs (`A-1.png`–`Z-2.png`)
- `Media/lower/` - 12 lowercase-named PNGs (`b-1.png`–`r-2.png`)
- `Media/extra/` - 4 PNGs (`active.png`–`inactive.png` - `black.png` - `white.png`)


### `Chess/`
To be continued (hopefully)

---

