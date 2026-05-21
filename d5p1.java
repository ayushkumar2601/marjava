class FactorialException {
    public static void main(String args[]) {
        try {
            int n = Integer.parseInt(args[0]);

            if (n < 0) {
                throw new IllegalArgumentException("Negative number not allowed");
            }

            long fact = 1;

            for (int i = 1; i <= n; i++) {
                fact *= i;
            }

            System.out.println("Factorial = " + fact);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("No argument provided");

        } catch (NumberFormatException e) {
            System.out.println("Enter an integer only");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}