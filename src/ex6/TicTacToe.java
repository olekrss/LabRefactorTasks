//package ex6;
//
//public class TicTacToe {
//	public StringBuffer board;
//
//	public TicTacToe(String s) {
//		board = new StringBuffer(s);
//	}
//
//	public TicTacToe(String s, int position, char player) {
//		board = new StringBuffer(s);
//		board.setCharAt(position, player);
//	}
//
//	public int suggestMove(char player) {
//		for (int i = 0; i < 9; i++) {
//			if (board.charAt(i) == '-') {
//				TicTacToe game = makeMove(i, player);
//				if (game.winner() == player)
//					return i;
//			}
//		}
//
//		for (int i = 0; i < 9; i++) {
//			if (board.charAt(i) == '-')
//				return i;
//		}
//
//		return -1;
//	}
//
//	public TicTacToe makeMove(int i, char player) {
//		return new TicTacToe(board.toString(), i, player);
//	}
//
//	public char winner() {
//		// check for horizontal winner
//		for (int i = 0; i < 9; i += 3) {
//			if (board.charAt(i) != '-'
//					&& board.charAt(i + 1) == board.charAt(i)
//					&& board.charAt(i + 2) == board.charAt(i))
//				return board.charAt(i);
//		}
//
//		// check for vertical winner
//		for (int i = 0; i < 3; ++i) {
//			if (board.charAt(i) != '-'
//					&& board.charAt(i + 3) == board.charAt(i)
//					&& board.charAt(i + 6) == board.charAt(i))
//				return board.charAt(i);
//		}
//
//		// check for diagonal winner
//		if (board.charAt(0) != '-' && board.charAt(4) == board.charAt(0)
//				&& board.charAt(8) == board.charAt(0))
//			return board.charAt(0);
//		if (board.charAt(2) != '-' && board.charAt(4) == board.charAt(2)
//				&& board.charAt(6) == board.charAt(2))
//			return board.charAt(2);
//
//		// no winner yet
//		return '-';
//	}
//}

package ex6;

public class TicTacToe {
	private static final char EMPTY_CELL = '-';
	private static final int BOARD_SIZE = 9;
	private static final int NO_MOVE = -1;
	private static final int[][] WINNING_LINES = {
			{0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
			{0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // columns
			{0, 4, 8}, {2, 4, 6}             // diagonals
	};

	public StringBuffer board;

	public TicTacToe(String s) {
		board = new StringBuffer(s);
	}

	public TicTacToe(String s, int position, char player) {
		board = new StringBuffer(s);
		board.setCharAt(position, player);
	}

	public int suggestMove(char player) {
		int winningMove = findWinningMove(player);
		if (winningMove != NO_MOVE) {
			return winningMove;
		}
		return findFirstAvailableMove();
	}

	public TicTacToe makeMove(int i, char player) {
		return new TicTacToe(board.toString(), i, player);
	}

	public char winner() {
		for (int[] line : WINNING_LINES) {
			char lineWinner = lineWinner(line[0], line[1], line[2]);
			if (lineWinner != EMPTY_CELL) {
				return lineWinner;
			}
		}
		return EMPTY_CELL;
	}

	private char lineWinner(int first, int second, int third) {
		char candidate = board.charAt(first);
		if (candidate != EMPTY_CELL
				&& board.charAt(second) == candidate
				&& board.charAt(third) == candidate) {
			return candidate;
		}
		return EMPTY_CELL;
	}

	private int findWinningMove(char player) {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (board.charAt(i) == EMPTY_CELL && makeMove(i, player).winner() == player) {
				return i;
			}
		}
		return NO_MOVE;
	}

	private int findFirstAvailableMove() {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (board.charAt(i) == EMPTY_CELL) {
				return i;
			}
		}
		return NO_MOVE;
	}
}
