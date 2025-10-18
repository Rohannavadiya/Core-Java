// Write a java program to create built in exception for divided by zero and array index out of bound using multiple catch block and finally block. (Static input)
class ExceptionDemo {
	public static void main(String[] args) {
		int a=10;
		int b=0;
		int[] arr={1,2,3};
		
		try {
            System.out.println("Result of division: " + (a / b));
        } catch (ArithmeticException arith) {
            System.out.println("Error: Division by zero is not allowed.");
        }

        try {
            System.out.println("Accessing 5th element: " + arr[4]);
        } catch (ArrayIndexOutOfBoundsException aiobe) {
            System.out.println("Error: Array index out of bound.");
        } finally {
            System.out.println("Finally block executed.");
        }
		
		// try {
			// System.out.println("Result of division: " + (a / b));
			// System.out.println("Accessing 5th element: " + arr[4]);
		// } catch (ArithmeticException arith) {
            // System.out.println("Error: Division by zero is not allowed.");
        // } catch (ArrayIndexOutOfBoundsException aiobe) {
            // System.out.println("Error: Array index out of bound.");
        // } finally {
            // System.out.println("Finally block executed.");
        // }
	}
}