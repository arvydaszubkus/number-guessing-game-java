public class NumberGuessingGame {

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        java.util.concurrent.ThreadLocalRandom rng = java.util.concurrent.ThreadLocalRandom.current();

        System.out.println("=== Number Guessing Game ===");

        boolean playAgain = true;
        while (playAgain) {
            int secret = rng.nextInt(1, 101); // number in [1, 100]
            int attempts = 0;

            System.out.println("\nI'm thinking of a number between 1 and 100. Try to guess it!");

            while (true) {
                System.out.print("Enter your guess: ");
                String line = scanner.nextLine().trim();

                if (line.isEmpty()) {
                    System.out.println("Please type a number.");
                    continue;
                }

                int guess;
                try {
                    guess = Integer.parseInt(line);
                } catch (NumberFormatException e) {
                    System.out.println("That's not a valid integer. Try again.");
                    continue; // invalid input doesn't count as an attempt
                }

                attempts++;

                if (guess < secret) {
                    System.out.println("Too low.");
                } else if (guess > secret) {
                    System.out.println("Too high.");
                } else {
                    System.out.printf("Correct! You guessed the number in %d attempt%s.%n",
                            attempts, attempts == 1 ? "" : "s");
                    break;
                }
            }

            System.out.print("Play again? (y/n): ");
            String resp = scanner.nextLine().trim().toLowerCase();
            playAgain = resp.equals("y") || resp.equals("yes");
        }

        System.out.println("Thanks for playing — goodbye!");
        // do not close scanner to avoid closing System.in in some IDE environments
    }
}
