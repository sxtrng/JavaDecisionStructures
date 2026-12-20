public class Java_if_statments_Zero {
	public static void main(String[] args) {
		
		int x = 1;
		int y = 10;

		System.out.printf("Two numbers, %d and %d.  Which is greater?\n", x, y);

		if (x == y) {
			System.out.printf("%d = %d\n", x, y);
			System.out.printf("%d is equal to %d\n", x, y);
		}

		if (x > y) {
			System.out.printf("%d > %d\n", x, y);
			System.out.printf("%d is greater than %d\n", x, y);
		}

		if (x >= y) {
			System.out.printf("%d >= %d\n", x, y);
			System.out.printf("%d is greater than, or equal to %d\n", x, y);
		}

		if (x < y) {
			System.out.printf("%d < %d\n", x, y);
			System.out.printf("%d is less than %d\n", x, y);
		}

		if (x <= y) {
			System.out.printf("%d <= %d\n", x, y);
			System.out.printf("%d is less than, or equal to %d\n", x, y);
		}

	}
}