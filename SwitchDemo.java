class SwitchDemo {
	void sum(int a, int b) {
		System.out.println(a + b);
	}

	void sub(int a, int b) {
		System.out.println(a - b);
	}

	void mult(int a, int b) {
		System.out.println(a * b);
	}

	void div(int a, int b) {
		System.out.println(a / b);
	}

	public static void main(String a[]) {
		int x = 10;
		int y = 20;
		SwitchDemo obj = new SwitchDemo();
		System.out.println("MENU : ");
		System.out.println("1. Addition");
		System.out.println("2. Substraction");
		System.out.println("3. Multiplication");
		System.out.println("4. Division");
		int choice = 1;
		switch (choice) {
			case 1:
				obj.sum(x, y);
				break;
			case 2:
				obj.sum(x, y);
				break;
			case 3:
				obj.sum(x, y);
				break;
			case 4:
				obj.sum(x, y);
				break;
			default:
				System.out.println("WRONG choice");

		}
	}
}