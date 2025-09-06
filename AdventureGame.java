package Games;
import java.util.Scanner;
public class AdventureGame {
	public static void main(String[] args) {
		while(true) {
			if(!playGame(choice))
		}
		int health =100;
		int coin = 1000;
		Scanner choice = new Scanner(System.in);
		System.out.println("You are traveling through Frostveil when bandits block your path.\n(a) Fight them\n(b) Pay them");
		char choice1 = choice.next().charAt(0);
		if (choice1=='a' || choice1=='A'|| choice1=='1' ) {
			health -= 100;
			coin +=500;
			System.out.println("You defeat the bandits and gain loot, but your health drops.");
			System.out.println("Health : "+ health);
			System.out.println("Coin: "+coin);
		}
		else if(choice1=='b' || choice1=='B' || choice1=='2' ) {
			health = health;
			coin-= coin-500;
			System.out.println("You lose gold, but you avoid injury and keep traveling safely.");
			System.out.println("Health : "+ health);
			System.out.println("Coin: "+coin);
		}
		else {
			
			System.out.println("Please choose between (a) and (b)");
		}
	}

}
