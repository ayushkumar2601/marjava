import java.util.Scanner;

class InvalidCharacterException extends Exception {
    InvalidCharacterException(String msg) {
        super(msg);
    }
}

class CharacterCounter {
    int count = 0;

    void addCharacter(char ch) throws InvalidCharacterException {
        if (!Character.isLetter(ch)) {
            throw new InvalidCharacterException("Non-alphabet character found");
        }

        count++;
    }

    void display() {
        System.out.println("Total alphabets = " + count);
    }
}

class TestCharacter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        CharacterCounter obj = new CharacterCounter();

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        try {
            for (int i = 0; i < str.length(); i++) {
                obj.addCharacter(str.charAt(i));
            }

            obj.display();

        } catch (InvalidCharacterException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}