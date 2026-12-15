//package ex1;
//
//public class Matcher {
//	public Matcher() {
//	}
//
//	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {
//
//		// Clip "too-large" values
//		for (int i = 0; i < actual.length; i++)
//			if (actual[i] > clipLimit)
//				actual[i] = clipLimit;
//
//		// Check for length differences
//		if (actual.length != expected.length)
//			return false;
//
//		// Check that each entry within expected +/- delta
//		for (int i = 0; i < actual.length; i++)
//			if (Math.abs(expected[i] - actual[i]) > delta)
//				return false;
//
//		return true;
//	}
//}

package ex1;

public class Matcher {

	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {
		if (!hasMatchingLength(expected, actual)) {
			return false;
		}
		return isWithinDelta(expected, actual, clipLimit, delta);
	}

	private boolean hasMatchingLength(int[] expected, int[] actual) {
		return actual.length == expected.length;
	}

	private boolean isWithinDelta(int[] expected, int[] actual, int clipLimit, int delta) {
		for (int i = 0; i < actual.length; i++) {
			int clippedActual = Math.min(actual[i], clipLimit);
			if (Math.abs(expected[i] - clippedActual) > delta) {
				return false;
			}
		}
		return true;
	}
}