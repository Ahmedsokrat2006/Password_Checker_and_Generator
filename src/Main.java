import java.util.*;

public class Main {


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("=========================================");
        System.out.println("     PASSWORD CHECKER & GENERATOR");
        System.out.println("=========================================");

        boolean running = true;
        while (running) {
            mainMenu();
            String choice = input.nextLine();
            switch (choice) {
                case "1":
                    System.out.print("Enter password to check: ");
                    String password = input.nextLine();
                    int score = checkPasswordStrength(password);
                    System.out.println("Strength Score: " + score + "/10");
                    if (score < 5) {
                        System.out.println("Verdict: WEAK");
                    } else if (score < 8) {
                        System.out.println("Verdict: MODERATE");
                    } else {
                        System.out.println("Verdict: STRONG");
                    }
                    System.out.println("Details: [Upper: " + countUppercase(password) +
                            " | Lower: " + countLowercase(password) +
                            " | Numbers: " + countNumbers(password) +
                            " | Symbols: " + countSymbols(password) + "]");
                    break;
                case "2":
                    int length = 0;
                    while (length < 8) {
                        System.out.print("Enter Password length (minimum 8): ");
                        try {
                            String inp = input.nextLine();
                            length = Integer.parseInt(inp);

                            if (length < 8) {
                                System.out.println("Length must be at least 8.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number.");
                        }
                    }
                    String Password = generatePassword(length);
                    System.out.println("Generated Password: " + Password);
                    System.out.println("(Score: " + checkPasswordStrength(Password) + "/10)");
                    break;
                case "3":
                    System.out.println("Exiting application....");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
            System.out.println();
        }
    }

    public static void mainMenu() {
        System.out.println("--- Main Menu ---");
        System.out.println("1. Check Password Strength");
        System.out.println("2. Generate New Password");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    public static int checkPasswordStrength(String password) {
        int length = password.length();
        boolean hasUpper = countUppercase(password) > 0;
        boolean hasLower = countLowercase(password) > 0;
        boolean hasDigit = countNumbers(password) > 0;
        boolean hasSymbol = countSymbols(password) > 0;

        int score = 0;

        if (length < 8) {
            score = 1;
            if (hasUpper || hasLower || hasDigit)
                score++;
            return score;
        } else {
            score += 3;
            if (length >= 12)
                score += 1;
        }

        if (hasUpper)
            score += 2;
        if (hasLower)
            score += 2;
        if (hasDigit)
            score += 1;
        if (hasSymbol)
            score += 1;

        return Math.min(score, 10);
    }

    public static int countUppercase(String password) {
        int count = 0;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c))
                count++;
        }
        return count;
    }

    public static int countLowercase(String password) {
        int count = 0;
        for (char c : password.toCharArray()) {
            if (Character.isLowerCase(c))
                count++;
        }
        return count;
    }

    public static int countNumbers(String password) {
        int count = 0;
        for (char c : password.toCharArray()) {
            if (Character.isDigit(c))
                count++;
        }
        return count;
    }

    public static int countSymbols(String password) {
        int count = 0;
        for (char c : password.toCharArray()) {
            if (!Character.isLetterOrDigit(c))
                count++;
        }
        return count;
    }

    public static String generatePassword(int length) {
        Random random = new Random();
        String upperCase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowerCase = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String symbols = "!@#$%^&*()-_=+[]{}|;:,.<>?/";
        String password = "";
        password += upperCase.charAt(random.nextInt(upperCase.length()));
        password += lowerCase.charAt(random.nextInt(lowerCase.length()));
        password += digits.charAt(random.nextInt(digits.length()));
        password += symbols.charAt(random.nextInt(symbols.length()));
        String chars = upperCase + lowerCase + digits + symbols;
        for(int i = 4; i < length ; i++){
            password += chars.charAt(random.nextInt(chars.length()));
        }
        return password;
    }
}