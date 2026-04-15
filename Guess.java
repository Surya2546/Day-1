class Guess{
    public static void main(String[] args) {
        int number = 1+(int)(999 * Math.random()); // The number to guess
        int guess = 0; // The user's guess

        java.util.Scanner scanner = new java.util.Scanner(System.in);

        while (guess != number) {
            System.out.print("Guess a number between 1 and 1000: ");
            guess = scanner.nextInt();

            if (guess < number) {
                System.out.println("Too low! It is greater than " + guess + ". Try again.");
            } else if (guess > number) {
                System.out.println("Too high! It is less than " + guess + ". Try again.");
            } else {
                System.out.println("Congratulations! You guessed the number.");
            }
        }

        scanner.close();
    }
}