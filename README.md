# BYT Task 11 - Refactoring

Description of code smells and refactoring techniques. Original code downloaded from Teams was commented out for comparing with refactored ones.

## Exercise 1 - `Matcher`
**Code smells:**
- **Long method and duplicated code:** `match()` checked array lengths, clipped values, and checked deltas all in one place using two separate loops over `actual`.
- **Side effect in query:** The method modified the `actual` array directly while returning a boolean.

**Refactoring:**
- **Extract method:** Moved the checks into `hasMatchingLength()` and `isWithinDelta()`.
- **Separate query from modifier:** Used `Math.min()` during comparison instead of modifying the caller's array.

## Exercise 2 - `Configuration`
**Code smells:**
- **Duplicated code:** Reading properties, checking for `null`, parsing integers, and checking `> 0` and `% interval == 0` were repeated three times.
- **Long method:** `load()` handled parsing and validation for every field in one big method.
- **Reused temporary variables:** `valueString` and `value` were reused across different blocks.

**Refactoring:**
- **Extract method / parameterize method:** Created `parsePositiveInt()` and `parseIntervalMultiple()` to handle property lookup and validation in one place.
- **Split temporary variable:** Used separate local variables inside each helper method.

## Exercise 3 - `Expression`
**Code smells:**
- **Switch statement:** `evaluate()` used a `switch` on `char op` to decide which operation to run.
- **Temporary fields:** `value` was only used for constants, while `left` and `right` were only used for binary operations.
- **Primitive obsession:** Used a raw `char` instead of polymorphic types to represent expression behavior.

**Refactoring:**
- **Replace type code with polymorphism:** Replaced the `switch` and `char` type code with a `Node` interface implemented by `ConstantNode` and `BinaryNode` (using `IntBinaryOperator`), keeping the original constructors so existing tests still work.

## Exercise 4 - `Person` and `Client1`–`Client4`
**Code smells:**
- **Data class:** `Person` only held public fields and had no methods.
- **Feature envy:** `Client1`–`Client4` accessed `Person`'s fields directly to format names.
- **Duplicated code:** Checking if `middle != null` and formatting `"Last, First Middle"` was repeated across `Client2`, `Client3`, and `Client4`.
- **Public fields:** `first`, `middle`, and `last` were exposed as `public`.

**Refactoring:**
- **Encapsulate field:** Made `Person`'s fields `private final` and added getters.
- **Move method:** Moved name formatting into `Person` (`formatFirstLast()` and `formatLastFirst()`) and updated the client classes to call them.

## Exercise 5 - `CsvWriter`
**Code smells:**
- **Divergent change:** `CsvWriter` mixed CSV formatting/escaping logic with `System.out` printing, so changes to either one required editing the same class.
- **Hardcoded dependency:** Direct calls to `System.out` made it impossible to write CSV output to another stream.

**Refactoring:**
- **Extract class:** Moved formatting and quote escaping into `CsvFormatter`, leaving `CsvWriter` to handle writing lines.
- **Dependency injection:** Added a `CsvWriter(PrintStream)` constructor while keeping the default constructor for `System.out`.

## Exercise 6 - `TicTacToe`
**Code smells:**
- **Long method:** `winner()` checked all rows, columns, and diagonals in one method with hardcoded index math.
- **Duplicated code:** Checking three matching cells was repeated four times in `winner()`, and looping through the board for `'-'` was repeated twice in `suggestMove()`.
- **Magic numbers:** Board size (`9`), empty cell (`'-'`), and winning index positions were hardcoded.

**Refactoring:**
- **Replace magic number with symbolic constant:** Added `EMPTY_CELL`, `BOARD_SIZE`, `NO_MOVE`, and a `WINNING_LINES` array.
- **Extract method:** Extracted `lineWinner()`, `findWinningMove()`, and `findFirstAvailableMove()` to remove duplicated loops and simplify `winner()` and `suggestMove()`.