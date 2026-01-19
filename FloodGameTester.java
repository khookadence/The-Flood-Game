package code;

import java.util.Scanner;

public class FloodGameTester {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		int turn = 1, menuChoice = 0, move = 0;
		char playAgain = 'N';
		
		do {
			FloodGame FG = new FloodGame(10, 10);
			FG.display();
			System.out.println();
			
			do {
				
				System.out.println("Welcome to the Flood Game");
				System.out.println("0. Exit Program");
				System.out.println("1. Play Game");
				menuChoice = input.nextInt();
				
			}while(menuChoice < 0 || menuChoice > 1);
				
			do {
				
				if(menuChoice == 1) {
					FG.display();
					System.out.println("\nTurn: " + turn + "/25");
					System.out.print("Move: ");
					move = input.nextInt();
					
					FG.flood(move);
					turn++;
				}
						
				if(FG.checkWin(move) == true && turn <= 25) {
					menuChoice = 0;
					System.out.println("You won in " + turn + " turns!");
				}
				
				if(FG.checkWin(move) == true && turn > 25) {
					menuChoice = 0;
					int difference = turn - 25;
					System.out.println("You lost. You took " + difference + "extra turns");		
				}
							
			}while(menuChoice != 0);
			
			FG.display();
			System.out.println("Would you like to play again? [Y/N]");
			playAgain = input.next().charAt(0);
			
		}while(playAgain == 'Y');
		
	}

}
