//package ex4;
//
//public class Person {
//	public String last;
//
//	public String first;
//
//	public String middle;
//
//	public Person(String last, String first, String middle) {
//		this.last = last;
//		this.first = first;
//		this.middle = middle;
//	}
//}

package ex4;

public class Person {
	private final String last;
	private final String first;
	private final String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	public String getLast() {
		return last;
	}

	public String getFirst() {
		return first;
	}

	public String getMiddle() {
		return middle;
	}

	public String formatFirstLast() {
		if (middle == null) {
			return first + " " + last;
		}
		return first + " " + middle + " " + last;
	}

	public String formatLastFirst() {
		if (middle == null) {
			return last + ", " + first;
		}
		return last + ", " + first + " " + middle;
	}
}