import java.util.Scanner;

public class Prime_Number_Program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		/*
		 * System.out.print("Enter a number ");
		 * int num = sc.nextInt();

		System.out.println("\n==================");

		for(int i = 0; i <= num; i++) 
		{
			System.out.println(i + "\t\t" + (num - i));
		}
		 */

		String playAgain;

		do {

			System.out.println("Welcome to my Prime Number Program\nPlease select one of the following:\n1) Prime Number Checker\n2) Print the Primes from 1-100\n3) Goldbach's Conjecture Calculator");
			int choice = sc.nextInt();

			// Asks the user to input an integer and then runs primeCheck
			// if isPrime is true, then it says it's prime
			// if isPrime is false then it says it's not prime
			// also always says 1 is not prime
			if(choice == 1) {
				System.out.print("\nPlease input an integer: ");
				int num1 = sc.nextInt();
				boolean isPrime = primeCheck(num1);
				if(isPrime == false)
					System.out.println("It was not prime");
				else if(isPrime)
					System.out.println("It was prime");
				else if(num1 == 1)
					System.out.println("It was not prime");

				// Runs through all of the numbers 1-100 and uses primeCheck
				// if primeCheck results in true, that number prints
			}
			else if(choice == 2) {
				for(int i = 2; i <= 100; i++) 
				{
					boolean isPrime = primeCheck(i);
					if(isPrime == true)
						System.out.println(i);
				}
			}

			// runs through all of the numbers that add up to the even number
			// the user inputs
			// uses primeCheck to see if each addend is prime and not 1 
			else if(choice == 3) {
				System.out.println("Please input an even number greater than 2: ");
				int num3 = sc.nextInt();
				for(int i = 0; i <= num3 / 2; i++) 
				{
					int lessNum3 = num3 - i;
					//System.out.println(i + "\t\t" + (lessNum3));

					if(primeCheck(i) && primeCheck(lessNum3) && i != 1 && lessNum3 != 1) {
						System.out.println(i + " + " + lessNum3);
					}


				}
			}
			// do while loops allows for the play again
			System.out.print("\nWould you like to use the program again? (Y/N): ");
			sc.nextLine();
			playAgain = sc.nextLine();
			System.out.println("\n");

		} while(playAgain.equalsIgnoreCase("y"));




	}
	// If the integer % any number = 0 (meaning it was evenly divided by it) and
	// the number it was divided by was not 1 or itself (because prime numbers
	// can be divided by 1 and itself) the program returns false, as the integer
	// is not prime.
	// Otherwise it returns true
	public static boolean primeCheck(int x) {

		Scanner sc = new Scanner(System.in);


		for(int i = 1; i <= x; i++) {
			if(x % i == 0 && i != 1 && i != x) {
				return false;
			}
		}
		return true;
	}




}



