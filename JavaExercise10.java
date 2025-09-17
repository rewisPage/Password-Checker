package prototype;

/*
 * Password Strength Checker
 * Write a program that:
 * 
 * Prompts the user to enter a password.
 * Checks the strength of the password based on the following criteria:
 * Contains at least 8 characters.
 * Contains both uppercase and lowercase letters.
 * Contains at least one digit.
 * Displays "Strong Password" if all criteria are met and "Weak Password" otherwise.
 */

import java.util.Scanner;

public class JavaExercise10 
{

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner (System.in);
		
		System.out.println("PASSWORD CHECKER:");
		System.out.print("Enter the password: ");
		String password = scanner.nextLine();
		
		boolean passwordLength = false;
		boolean passwordHasUppercase = false;
		boolean passwordHasLowercase = false;
		boolean passwordHasDigit = false;
		
		if (password.length() >= 8)
		{
			passwordLength = true;
		}
		
		for (int i = 0; i < password.length(); i++)
		{
			char passwordLetter = password.charAt(i);
			
			if (Character.isUpperCase(passwordLetter))
			{
				passwordHasUppercase = true;
			}
			else if (Character.isLowerCase(passwordLetter))
			{
				passwordHasLowercase = true;
			}
			else if (Character.isDigit(passwordLetter))
			{
				passwordHasDigit = true;
			}
		}
		
		System.out.println("\nRESULT: ");
		if (passwordLength && passwordHasUppercase && passwordHasLowercase && passwordHasDigit)
		{
			System.out.println("Strong Password");
		}
		else
		{
			System.out.println("Weak Password \n\nA Password must contain: \n1. Both uppercase and lowercase letters \n2. At least 8 characters \n3. At least 1 digit.");
		}
		
		scanner.close();
		
	}

}
