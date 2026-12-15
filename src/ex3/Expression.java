//package ex3;
//
//public class Expression {
//
//	private char op;
//
//	private Expression left;
//
//	private Expression right;
//
//	private int constant;
//
//	public Expression(int constant) {
//		this.op = 'c';
//		this.constant = constant;
//	}
//
//	public Expression(char op, Expression left, Expression right) {
//		this.op = op;
//		this.left = left;
//		this.right = right;
//	}
//
//	public int evaluate() {
//		switch (op) {
//		case 'c':
//			return constant;
//		case '+':
//			return left.evaluate() + right.evaluate();
//		case '-':
//			return left.evaluate() - right.evaluate();
//		case '*':
//			return left.evaluate() * right.evaluate();
//		case '/':
//			return left.evaluate() / right.evaluate();
//		default:
//			throw new IllegalStateException();
//		}
//	}
//}

package ex3;

import java.util.function.IntBinaryOperator;

public class Expression {

	private interface Node {
		int evaluate();
	}

	private static final class ConstantNode implements Node {
		private final int value;

		private ConstantNode(int value) {
			this.value = value;
		}

		@Override
		public int evaluate() {
			return value;
		}
	}

	private static final class BinaryNode implements Node {
		private final Expression left;
		private final Expression right;
		private final IntBinaryOperator operator;

		private BinaryNode(Expression left, Expression right, IntBinaryOperator operator) {
			this.left = left;
			this.right = right;
			this.operator = operator;
		}

		@Override
		public int evaluate() {
			return operator.applyAsInt(left.evaluate(), right.evaluate());
		}
	}

	private final Node root;

	public Expression(int value) {
		this.root = new ConstantNode(value);
	}

	public Expression(char op, Expression left, Expression right) {
		this.root = createBinaryNode(op, left, right);
	}

	public int evaluate() {
		return root.evaluate();
	}

	private static Node createBinaryNode(char op, Expression left, Expression right) {
		return switch (op) {
			case '+' -> new BinaryNode(left, right, Integer::sum);
			case '-' -> new BinaryNode(left, right, (a, b) -> a - b);
			case '*' -> new BinaryNode(left, right, (a, b) -> a * b);
			case '/' -> new BinaryNode(left, right, (a, b) -> a / b);
			default -> throw new IllegalArgumentException("Unknown operator: " + op);
		};
	}
}