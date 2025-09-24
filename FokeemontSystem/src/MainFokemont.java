import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class MainFokemont {

	Scanner scan = new Scanner(System.in);
	ArrayList<FokeemonT> arrFokemont = new ArrayList<>();
	Random rand = new Random();

	void printMenu() {
		System.out.println("FokeemonT");
		System.out.println("1. Insert Fokeemont");
		System.out.println("2. View Fokeemont");
		System.out.println("3. Exit");
		System.out.print(">> ");
	}

	public boolean checkAlphabetic(String fokemontName) {
		boolean checkExceptLetter = false;
		for (int i = 0; i < fokemontName.length(); i++) {
			char karakter = fokemontName.charAt(i);
			if (Character.isLetter(karakter) == false) {
				checkExceptLetter = true;
			}
		}
		if (checkExceptLetter) {
			return false;
		} else {
			return true;
		}

	}

	public boolean checkUnique(String fokemontName) {

		for (int i = 0; i < arrFokemont.size(); i++) {
			if (arrFokemont.get(i).fokemontName.equals(fokemontName)) {
				return false;
			}
		}
		return true;
	}

	public String generateId(String fokemontName) {
		String starting = "PI";
		char firstCharacter = fokemontName.charAt(rand.nextInt(fokemontName.length()));
		char secondCharacster = fokemontName.charAt(rand.nextInt(fokemontName.length()));
		String randomNumber = String.format("%03d", rand.nextInt(1000));

		String result = starting + firstCharacter + secondCharacster + randomNumber;
		
		return result;
	}

	void insertFokemont() {

		String fokemontName;
		while (true) {
			System.out.print("Input Fokeemont name : ");
			fokemontName = scan.nextLine();
			if (checkAlphabetic(fokemontName) == true && checkUnique(fokemontName) == true) {
				break;
			}
		}

		String fokemontType;
		while (true) {
			System.out.print("Input Fokeemont type [Grass | Water ] : ");
			fokemontType = scan.nextLine();
			if (fokemontType.equals("Fire")) {
				break;
			} else if (fokemontType.equals("Grass")) {
				break;
			} else if (fokemontType.equals("Water")) {
				break;
			}
		}

		Integer hp;
		while (true) {
			System.out.print("Input HP : ");
			hp = scan.nextInt();
			scan.nextLine();
			if (hp >= 100 && hp <= 200) {
				break;
			}
		}

		Integer attack;
		while (true) {
			System.out.print("Input Attack : ");
			attack = scan.nextInt(); scan.nextLine();
			if (attack > 100 && attack < 200) {
				break;
			}
		}

		String abilities ="";
		while (true) {
			System.out.print("Input Abiities : ");
			abilities = scan.nextLine();
			String[] words = abilities.split(" ");
			if (words.length >= 2) {
				break;
			}
		}

		String fokemontId = (generateId(fokemontName));
		
		FokeemonT fokeemont = new FokeemonT(fokemontId, fokemontName, fokemontType, hp, attack, abilities);
		arrFokemont.add(fokeemont);
	}

	void viewFokedex() {
		if (arrFokemont.isEmpty()) {
			System.out.println("There is no FokeemonT!");
			System.out.println("Press enter to continue...");
		} else {
			for (int i = 0; i < arrFokemont.size(); i++) {
				System.out.println(arrFokemont.get(i).fokemontId);
				System.out.println(arrFokemont.get(i).fokemontName);
				System.out.println(arrFokemont.get(i).fokemontType);
				System.out.println(arrFokemont.get(i).hp);
				System.out.println(arrFokemont.get(i).abilities);
				System.out.println("Press enter to continue..");
			}
		}
	}

	public MainFokemont() {
		while (true) {
			printMenu();
			int choose = scan.nextInt();
			scan.nextLine();

			if (choose == 1) {
				insertFokemont();
			} else if (choose == 2) {
				viewFokedex();
			} else if (choose == 3) {
				System.out.println("Thank You");
				break;
			}

		}

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new MainFokemont();
	}

}
