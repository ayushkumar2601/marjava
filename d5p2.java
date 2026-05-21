import java.util.Scanner;

class NoMatchFoundException extends Exception {
    NoMatchFoundException(String msg) {
        super(msg);
    }
}

class TestMatch {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.nextLine();

        try {
            if (!str.equals("University")) {
                throw new NoMatchFoundException("String does not match");
            }

            System.out.println("String matched");

        } catch (NoMatchFoundException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}