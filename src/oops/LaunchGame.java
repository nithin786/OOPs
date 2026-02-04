package oops;

import java.util.Scanner;

class Guesser
{
	int number;
	
	int guessingNumber()
	{
		System.out.println("Gussers please kindly guess the number ");
		Scanner scanner = new Scanner(System.in);
		int num= scanner.nextInt();
		return num;

	}
}
class Player
{
	int number;
	int guessingNumber() 
	{
		System.out.println("Player please kindly guess the number ");
		Scanner scanner = new Scanner(System.in);
		int num= scanner.nextInt();
		return num;

	}
}
class Umpire
{
	int numFromGuesser;
	int numFromPlayer1;
	int numFromPlayer2;
	int numFromPlayer3;
	
	void collectNumFromGuesser()
	{
		Guesser guesser = new Guesser();
		numFromGuesser=guesser.guessingNumber();
	}
	void collectNumFromPlayer()
	{
		Player player1 = new Player();
		Player player2 = new Player();
		Player player3 = new Player();
		numFromPlayer1=player1.guessingNumber();
		numFromPlayer2=player2.guessingNumber();
		numFromPlayer3=player3.guessingNumber();
		
	}
	void verify()
	{
		if(numFromGuesser==numFromPlayer1)
		{
			if(numFromGuesser==numFromPlayer2 && numFromGuesser==numFromPlayer3) 
			{
				System.out.println("Game Tied between all the player");

			}
			else if(numFromGuesser==numFromPlayer2) 
			{
				System.out.println("player 1 and 2 won the match");

			}
			else if(numFromGuesser==numFromPlayer3) {
				System.out.println("player 1 and 3 won the match");

			}
			else
			{
				System.out.println("player1 won the match");

			}

		}
		else if(numFromGuesser==numFromPlayer2)
		{
			if(numFromGuesser==numFromPlayer3)
			{
				System.out.println("player 2 and 3 won the match");

			}
			else 
			{
				System.out.println("player2 won the match");

			}
		}
		else if(numFromGuesser==numFromPlayer3) 
		{
			System.out.println("player3 won the match");
		}
		else 
		{
			System.out.println("no one won the match");

		}
	}
	
}

public class LaunchGame 
{

	public static void main(String[] args) 
	{
		System.out.println("welcome to the guessing name ");

		Umpire umpire= new Umpire();
		umpire.collectNumFromGuesser();
		umpire.collectNumFromPlayer();
		umpire.verify();

	}

}
