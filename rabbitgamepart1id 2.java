package rabbitsandcarrotsproject;

import java.util.Scanner;

public class rabbitgamepart1id {

	public static void main(String[] args) {

		int s = 0;
		int s1 = 0;
		int kazanılanhavuc = 0;
		int oyunpuantoplamı = 0;
		int ziyaretedilentavsan = 0;
		int ziyaretedilenfare = 0;
		int rabbit1lac = 0;
		int rabbit2lac = 0;
		int rabbit2lac1 = 0;
		int rabbit3lac = 0;
		int rabbit3lac1 = 0;
		int rabbit1lac1 = 0;
		int fare1 = 0;
		int fare1_1 = 0;
		int fare2 = 0;
		int fare2_1 = 0;
		int havuc1 = 0;
		int havuc1_1 = 0;
		int havuc2 = 0;
		int havuc2_1 = 0;
		int cennet = 0;
		int cennet_1 = 0;
		int hell = 0;
		int hell_1 = 0;
		int oyuncu = 0;
		int oyuncu_1 = 0;
		int kalanhavuc = kazanılanhavuc;
		System.out.println("**WELCOME TO CARROTS AND RABBİTS GAME**");
		gameRules();
		System.out.println();
		System.out.println("The game asks mathematical operations to win carrots");
		questionRules();
		System.out.println();
		otherRules();
		System.out.println();
		Scanner scanner = new Scanner(System.in);
		System.out.println("What do you want for the size of the game?");
		int size = scanner.nextInt();

		for (int i = 1; i <= size; i++) {
			for (int j = 1; j <= size - i; j++) {
				System.out.print("     ");
			}
			for (int j = 1; j <= (2 * i - 1); j++) {
				System.out.print("[" + i + "," + j + "]");
			}
			System.out.println();
		}
		rabbit1lac = (int) (Math.random() * (size) + 1);
		rabbit1lac1 = (int) (Math.random() * ((rabbit1lac * 2 - 1) - 1) + 1);
		rabbit2lac = (int) (Math.random() * (size) + 1);
		rabbit2lac1 = (int) (Math.random() * ((rabbit2lac * 2 - 1) - 1) + 1);
		while (rabbit1lac == rabbit2lac && rabbit1lac1 == rabbit2lac1) {
			rabbit2lac = (int) (Math.random() * (size) + 1);
			rabbit2lac1 = (int) (Math.random() * ((rabbit2lac * 2 - 1) - 1) + 1);
		}
		rabbit3lac = (int) (Math.random() * (size) + 1);
		rabbit3lac1 = (int) (Math.random() * ((rabbit3lac * 2 - 1) - 1) + 1);
		while ((rabbit3lac == rabbit2lac && rabbit3lac1 == rabbit2lac1)
				|| (rabbit3lac == rabbit1lac && rabbit3lac1 == rabbit1lac1)) {
			rabbit3lac = (int) (Math.random() * (size) + 1);
			rabbit3lac1 = (int) (Math.random() * ((rabbit3lac * 2 - 1) - 1) + 1);
		}
		System.out.println();
		System.out.println("RABBBİTS LOCATİONS");
		System.out.println("first rabbit location  : (" + rabbit1lac + "," + rabbit1lac1 + ")");
		System.out.println("second rabbit location : (" + rabbit2lac + "," + rabbit2lac1 + ")");
		System.out.println("last rabbit location   : (" + rabbit3lac + "," + rabbit3lac1 + ") ");
		System.out.println();

		fare1 = (int) (Math.random() * (size) + 1);
		fare1_1 = (int) (Math.random() * ((fare1 * 2 - 1) - 1) + 1);
		while ((fare1 == rabbit1lac && fare1_1 == rabbit1lac1) || (fare1 == rabbit2lac && fare1_1 == rabbit2lac1)
				|| (fare1 == rabbit3lac && fare1_1 == rabbit3lac1)) {
			fare1 = (int) (Math.random() * (size) + 1);
			fare1_1 = (int) (Math.random() * ((fare1 * 2 - 1) - 1) + 1);

		}
		fare2 = (int) (Math.random() * (size) + 1);
		fare2_1 = (int) (Math.random() * ((fare2 * 2 - 1) - 1) + 1);
		while ((fare2 == rabbit1lac && fare2_1 == rabbit1lac1) || (fare2 == rabbit2lac && fare2_1 == rabbit2lac1)
				|| (fare2 == rabbit3lac && fare2_1 == rabbit3lac1) || (fare2 == fare1 && fare2_1 == fare1_1)) {
			fare2 = (int) (Math.random() * (size) + 1);
			fare2_1 = (int) (Math.random() * ((fare2 * 2 - 1) - 1) + 1);
		}
		System.out.println("RATS LOCATİONS");
		System.out.println("fist rat : (" + fare1 + "," + fare1_1 + ")");
		System.out.println("second rat: (" + fare2 + "," + fare2_1 + ")");

		havuc1 = (int) (Math.random() * (size) + 1);
		havuc1_1 = (int) (Math.random() * ((havuc1 * 2 - 1) - 1) + 1);
		while ((havuc1 % 2 != 0 || havuc1_1 % 2 != 0) || ((havuc1 == fare1 && havuc1_1 == fare1_1)
				|| (havuc1 == fare2 && havuc1_1 == fare2_1) || (havuc1 == rabbit1lac && havuc1_1 == rabbit1lac1)
				|| (havuc1 == rabbit2lac && havuc1_1 == rabbit2lac1)
				|| (havuc1 == rabbit3lac && havuc1_1 == rabbit3lac1))) {
			havuc1 = (int) (Math.random() * (size) + 1);
			havuc1_1 = (int) (Math.random() * ((havuc1 * 2 - 1) - 1) + 1);

		}

		havuc2 = (int) (Math.random() * (size) + 1);
		havuc2_1 = (int) (Math.random() * ((havuc2 * 2 - 1) - 1) + 1);
		while ((havuc2 % 2 != 0 || havuc2_1 % 2 != 0) || ((havuc2 == fare1 && havuc2_1 == fare1_1)
				|| (havuc2 == fare2 && havuc2_1 == fare2_1) || (havuc2 == rabbit1lac && havuc2_1 == rabbit1lac1)
				|| (havuc2 == rabbit2lac && havuc2_1 == rabbit2lac1)
				|| (havuc2 == rabbit3lac && havuc2_1 == rabbit3lac1) || (havuc2 == havuc1 && havuc2_1 == havuc1_1))) {
			havuc2 = (int) (Math.random() * (size) + 1);
			havuc2_1 = (int) (Math.random() * ((havuc2 * 2 - 1) - 1) + 1);

		}
		System.out.println();
		System.out.println("CARROTS LOCATİON");
		System.out.println("First carrot : (" + havuc1 + ", " + havuc1_1 + ")");
		System.out.println("Second carrot:(" + havuc2 + ", " + havuc2_1 + ")");

		cennet = (int) (Math.random() * (size) + 1);
		cennet_1 = (int) (Math.random() * ((cennet * 2 - 1) - 1) + 1);
		while ((cennet == havuc1 && cennet_1 == havuc1_1) || (cennet == havuc2 && cennet_1 == havuc2_1)
				|| (cennet == fare1 && cennet_1 == fare1_1) || (cennet == fare2 && cennet_1 == fare1_1)
				|| (cennet == fare2 && cennet_1 == fare2_1) || (cennet == rabbit1lac && cennet_1 == rabbit1lac1)
				|| (cennet == rabbit2lac && cennet_1 == rabbit2lac1)
				|| (cennet == rabbit3lac && cennet_1 == rabbit3lac1)) {
			cennet = (int) (Math.random() * (size) + 1);
			cennet_1 = (int) (Math.random() * ((cennet * 2 - 1) - 1) + 1);
		}
		System.out.println();
		System.out.println("HEAVNE LOCATİON: (" + cennet + "," + cennet_1 + ")");
		hell = (int) (Math.random() * (size) + 1);
		hell_1 = (int) (Math.random() * ((hell * 2 - 1) - 1) + 1);
		while ((hell == havuc1 && hell_1 == havuc1_1) || (hell == havuc2 && hell_1 == havuc2_1)
				|| (hell == fare1 && hell_1 == fare1_1) || (hell == fare2 && hell_1 == fare1_1)
				|| (hell == fare2 && hell_1 == fare2_1) || (hell == rabbit1lac && hell_1 == rabbit1lac1)
				|| (hell == rabbit2lac && hell_1 == rabbit2lac1) || (hell == rabbit3lac && hell_1 == rabbit3lac1)
				|| (hell == cennet && hell_1 == cennet_1)) {
			hell = (int) (Math.random() * (size) + 1);
			hell_1 = (int) (Math.random() * ((hell * 2 - 1) - 1) + 1);
		}
		System.out.println();
		System.out.println("HELL LOCATİON : (" + hell + "," + hell_1 + ")");

		oyuncu = (int) (Math.random() * (size) + 1);
		oyuncu_1 = (int) (Math.random() * ((oyuncu * 2 - 1) - 1) + 1);
		while ((oyuncu == havuc1 && oyuncu_1 == havuc1_1) || (oyuncu == havuc2 && oyuncu_1 == havuc2_1)
				|| (oyuncu == fare1 && oyuncu_1 == fare1_1) || (oyuncu == fare2 && oyuncu_1 == fare1_1)
				|| (oyuncu == fare2 && oyuncu_1 == fare2_1) || (oyuncu == rabbit1lac && oyuncu_1 == rabbit1lac1)
				|| (oyuncu == rabbit2lac && oyuncu_1 == rabbit2lac1)
				|| (oyuncu == rabbit3lac && oyuncu_1 == rabbit3lac1) || (oyuncu == cennet && oyuncu_1 == cennet_1)
				|| (oyuncu == hell && oyuncu_1 == hell_1)) {
			oyuncu = (int) (Math.random() * (size) + 1);
			oyuncu_1 = (int) (Math.random() * ((oyuncu * 2 - 1) - 1) + 1);
		}

		while (exitHell(oyuncu, oyuncu_1, hell, hell_1)) {

		

				System.out.println();
				System.out.println("GAMER LOCATİON: (" + oyuncu + "," + oyuncu_1 + ")");
				System.out.println();
				System.out.println("Where do you want to move?");
				System.out.println();
				System.out.println("1)down  2)up  3)right  4)left");
				int chose = scanner.nextInt();
				System.out.println("How many steps will you move?");
				int move = scanner.nextInt();
				switch (chose) {
				case 1:
					if (canMove1(size, oyuncu, move)) {
						oyuncu = oyuncu + move;
					} else {
						System.out.println("you can't move down");
					}
					break;
				case 2:
					if (canMove2(oyuncu, move)) {
						oyuncu = oyuncu - move;
					} else {
						System.out.println("you can't move up");
					}
					break;
				case 3:
					if (canMove3(oyuncu, oyuncu_1, move)) {
						oyuncu_1 += move;
					} else {
						System.out.println("you can't move right");
					}
					break;
				case 4:
					if (canMove4(oyuncu_1, move)) {
						oyuncu_1 -= move;
					} else {
						System.out.println("you can't move left");
					}
					break;
				default:
					System.out.println("undefined number");
					break;

				}

				if (isThereACarrot(oyuncu, oyuncu_1, havuc1, havuc1_1, havuc2, havuc2_1)) {
					System.out.println(
							"YOU MANAGED TO FIND THE CARROT. NOW IF YOU DO THE PROCESS CORRECTLY YOU WILL WIN CARROTS :)");
					int a = (int) (Math.random() * 4);
					switch (a) {
					case 1:
						s = (int) (Math.random() * 10 + 1);
						s1 = (int) (Math.random() * 10 + 1);
						System.out.println(s + "+" + s1 + "?");
						int sonuc1 = scanner.nextInt();
						if (generateAQuestionPlus(sonuc1, s, s1)) {
							kazanılanhavuc += 5;
							kalanhavuc = kalanhavuc + 5;
							System.out.println("Your addition is correct, you gain 5 carrots.");
							System.out.println("total score                : " + oyunpuantoplamı);
							System.out.println("number of carrots earned   : " + kazanılanhavuc);
							System.out.println("number of remaining carrots: " + kalanhavuc);
							System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
							System.out.println("number of rats visited     : " + ziyaretedilenfare);

						} else {
							System.out.println("Your addition is false, you don't gain carrot!");
							System.out.println("total score                : " + oyunpuantoplamı);
							System.out.println("number of carrots earned   : " + kazanılanhavuc);

							System.out.println("number of remaining carrots: " + kalanhavuc);
							System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
							System.out.println("number of rats visited     : " + ziyaretedilenfare);

						}

						break;

					case 2:
						s = (int) (Math.random() * 10 + 1);
						s1 = (int) (Math.random() * 10 + 1);
						System.out.println(s + "-" + s1 + "?");
						int sonuc2 = scanner.nextInt();
						if (generateAQuestionMines(sonuc2, s, s1)) {
							kazanılanhavuc += 4;
							kalanhavuc = kalanhavuc + 4;
							System.out.println("Your subtraction is correct,you gain 4 carrots.");
							System.out.println("total score                : " + oyunpuantoplamı);
							System.out.println("number of carrots earned   : " + kazanılanhavuc);

							System.out.println("number of remaining carrots: " + kalanhavuc);
							System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
							System.out.println("number of rats visited     : " + ziyaretedilenfare);

						} else {
							System.out.println("Your subsraction is false, you don't gain carrot!");
							System.out.println("total score                : " + oyunpuantoplamı);
							System.out.println("number of carrots earned   : " + kazanılanhavuc);

							System.out.println("number of remaining carrots: " + kalanhavuc);
							System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
							System.out.println("number of rats visited     : " + ziyaretedilenfare);

						}
						break;

					case 3:
						s = (int) (Math.random() * 10 + 1);
						s1 = (int) (Math.random() * 10 + 1);
						System.out.println(s + "*" + s1 + "?");
						int sonuc3 = scanner.nextInt();
						if (generateAQuestionTimes(sonuc3, s, s1)) {
							kazanılanhavuc += 6;
							kalanhavuc = kalanhavuc + 6;
							System.out.println("your multiplication is correct,you gain 6 carrots.");
							System.out.println("total score                : " + oyunpuantoplamı);
							System.out.println("number of carrots earned   : " + kazanılanhavuc);
							System.out.println("number of remaining carrots: " + kalanhavuc);
							System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
							System.out.println("number of rats visited     : " + ziyaretedilenfare);

						} else {
							System.out.println("your multiplication is false, you don't gain carrot!");
							System.out.println("total score                : " + oyunpuantoplamı);
							System.out.println("number of carrots earned   : " + kazanılanhavuc);
							System.out.println("number of remaining carrots: " + kalanhavuc);
							System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
							System.out.println("number of rats visited     : " + ziyaretedilenfare);

						}
						break;

					case 0:
						s = (int) (Math.random() * 10 + 1);
						s1 = (int) (Math.random() * 10 + 1);
						System.out.println(s + "/" + s1 + "?");
						int sonuc4 = scanner.nextInt();
						if (generateAQuestionDel(sonuc4, s, s1)) {
							kazanılanhavuc += 7;
							kalanhavuc = kalanhavuc + 7;
							System.out.println("Your division is correct, you gain 7 carrots.");
							System.out.println("total score                : " + oyunpuantoplamı);
							System.out.println("number of carrots earned   : " + kazanılanhavuc);
							System.out.println("number of remaining carrots: " + kalanhavuc);
							System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
							System.out.println("number of rats visited     : " + ziyaretedilenfare);

						} else {
							System.out.println("Your division is false. You don't gain carrot!");
							System.out.println("total score                : " + oyunpuantoplamı);
							System.out.println("number of carrots earned   : " + kazanılanhavuc);
							System.out.println("number of remaining carrots: " + kalanhavuc);
							System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
							System.out.println("number of rats visited     : " + ziyaretedilenfare);

						}
						break;

					}

				} else if (isThereARat(oyuncu, oyuncu_1, fare1, fare1_1, fare2, fare2_1)) {
					ziyaretedilenfare += 1;
					kalanhavuc = kalanhavuc - 2;
					System.out.println("When you came to the area where the rats were, you lost 2 carrots :/");
					System.out.println("total score                : " + oyunpuantoplamı);
					System.out.println("number of carrots earned   : " + kazanılanhavuc);
					System.out.println("number of remaining carrots: " + kalanhavuc);
					System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
					System.out.println("number of rats visited     : " + ziyaretedilenfare);

				} else if (isThereARabbit1(oyuncu, oyuncu_1, rabbit1lac, rabbit1lac1)) {
					if (kalanhavuc >= 2) {
						ziyaretedilentavsan += 1;
						oyunpuantoplamı += 20;
						kalanhavuc = kalanhavuc - 2;
						System.out.println("This rabbit eats 2 carrots and earns 20 points");
						System.out.println("total score                : " + oyunpuantoplamı);
						System.out.println("number of carrots earned   : " + kazanılanhavuc);
						System.out.println("number of remaining carrots: " + kalanhavuc);
						System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
						System.out.println("number of rats visited     : " + ziyaretedilenfare);

					} else {
						System.out.println("You don't have enough carrots :/");
						System.out.println("That's why you lost 10 points!");
						oyunpuantoplamı -= 10;
						System.out.println();
						System.out.println("This rabbit eats 2 carrots and earns 20 points");
						System.out.println("total score                : " + oyunpuantoplamı);
						System.out.println("number of carrots earned   : " + kazanılanhavuc);
						System.out.println("number of remaining carrots: " + kalanhavuc);
						System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
						System.out.println("number of rats visited     : " + ziyaretedilenfare);

					}

				} else if (isThereARabbit2(oyuncu, oyuncu_1, rabbit2lac, rabbit2lac1)) {
					if (kalanhavuc >= 3) {
						ziyaretedilentavsan += 1;
						oyunpuantoplamı += 30;

						kalanhavuc = kalanhavuc - 3;
						System.out.println("This rabbit eats 3 carrots and earns 30 points");
						System.out.println("total score                : " + oyunpuantoplamı);
						System.out.println("number of carrots earned   : " + kazanılanhavuc);

						System.out.println("number of remaining carrots: " + kalanhavuc);
						System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
						System.out.println("number of rats visited     : " + ziyaretedilenfare);

					} else {
						System.out.println("You don't have enough carrots :/");
						System.out.println("That's why you lost 10 points!");
						oyunpuantoplamı -= 10;
						System.out.println();
						System.out.println("This rabbit eats 3 carrots and earns 30 points");
						System.out.println("total score                : " + oyunpuantoplamı);
						System.out.println("number of carrots earned   : " + kazanılanhavuc);

						System.out.println("number of remaining carrots: " + kalanhavuc);
						System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
						System.out.println("number of rats visited     : " + ziyaretedilenfare);

					}

				} else if (isThereARabbit3(oyuncu, oyuncu_1, rabbit3lac, rabbit3lac1)) {
					if (kalanhavuc >= 1) {
						ziyaretedilentavsan += 1;
						oyunpuantoplamı += 15;

						kalanhavuc = kalanhavuc - 1;

						System.out.println("This rabbit eats 1 carrot and earns 15 points.");
						System.out.println("total score                : " + oyunpuantoplamı);
						System.out.println("number of carrots earned   : " + kazanılanhavuc);

						System.out.println("number of remaining carrots: " + kalanhavuc);
						System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
						System.out.println("number of rats visited     : " + ziyaretedilenfare);

					} else {
						System.out.println("You don't have enough carrots :/");
						System.out.println("That's why you lost 10 points!");
						oyunpuantoplamı -= 10;
						System.out.println("This rabbit eats 1 carrot and earns 15 points.");
						System.out.println("total score                : " + oyunpuantoplamı);
						System.out.println("number of carrots earned   : " + kazanılanhavuc);

						System.out.println("number of remaining carrots: " + kalanhavuc);
						System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
						System.out.println("number of rats visited     : " + ziyaretedilenfare);

					}
				} else if (exitHeaven(oyuncu, oyuncu_1, cennet, cennet_1)) {
					System.out.println("You went to heaven, the game is over. YOUR SCOREBOARD:");
					System.out.println("total score                : " + oyunpuantoplamı);
					System.out.println("number of carrots earned   : " + kazanılanhavuc);

					System.out.println("number of remaining carrots: " + kalanhavuc);
					System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
					System.out.println("number of rats visited     : " + ziyaretedilenfare);
					if (oyunpuantoplamı > 50) {
						System.out.println("YOU WİNN !!");
					}
					break;
				}
				else if(!exitHell(oyuncu, oyuncu_1, hell, hell_1)) {
				System.out.println("YOU ENTERED HELL AND LOSE THE GAME.");
				System.out.println("total score                : " + 0);
				System.out.println("number of carrots earned   : " + 0);

				System.out.println("number of remaining carrots: " + 0);
				System.out.println("number of rabbits visited  : " + ziyaretedilentavsan);
				System.out.println("number of rats visited     : " + ziyaretedilenfare);
				}
		}

	}
	public static void gameRules() {

		System.out.println("You determine the area of the game\n" + "There are two rats in the game\n"
				+ "There are 3 rabbits in the game\n" + "There are two carrots in the game\n"
				+ "There are hell and heaven points in the game.");

	}

	public static void questionRules() {
		System.out.println("Correct addition gives you 5 carrots.\n" + "Correct substraction gives you 4 carrots\n"
				+ "Correct multiplication gives you 6 carrot ladles.\n" + "Correct division gives you 7 carrots.");

	}

	public static void otherRules() {
		System.out.println(
				"Rats eat two carrots.\n" + "Rabbits eat different amounts of carrots and earn different points.\n"
						+ "If you have insufficient amount of carrots to feed the rabbit, you will lose points.\n"
						+ "If you enter hell, everything resets to zero (0) and the game is over.");

	}

	public static boolean canMove1(int size, int oyuncu, int move) {
		if ((size - oyuncu) >= move) {
			return true;
		} else {
			return false;
		}

	}

	public static boolean canMove2(int oyuncu, int move) {
		if (oyuncu - 1 >= move) {
			return true;
		} else {
			return false;
		}

	}

	public static boolean canMove3(int oyuncu, int oyuncu_1, int move) {
		if (((oyuncu * 2 - 1) - oyuncu_1) >= move) {
			return true;
		} else {
			return false;
		}

	}

	public static boolean canMove4(int oyuncu_1, int move) {
		if (oyuncu_1 - 1 >= move) {
			return true;
		} else {
			return false;
		}

	}

	public static boolean isThereACarrot(int oyuncu, int oyuncu_1, int havuc1, int havuc1_1, int havuc2, int havuc2_1) {
		if (oyuncu == havuc1 && oyuncu_1 == havuc1_1 || oyuncu == havuc2 && oyuncu_1 == havuc2_1) {
			return true;
		} else {
			return false;
		}

	}

	public static boolean generateAQuestionPlus(int sonuc1, int s, int s1) {
		if (sonuc1 == s + s1) {
			return true;
		} else {
			return false;
		}

	}

	public static boolean isThereARabbit1(int oyuncu, int oyuncu_1, int rabbit1lac, int rabbit1lac1) {
		if (oyuncu == rabbit1lac && oyuncu_1 == rabbit1lac1) {
			return true;
		} else {
			return false;
		}

	}

	public static boolean isThereARabbit2(int oyuncu, int oyuncu_1, int rabbit2lac, int rabbit2lac1) {
		if (oyuncu == rabbit2lac && oyuncu_1 == rabbit2lac1) {

			return true;
		} else {
			return false;
		}

	}

	public static boolean isThereARabbit3(int oyuncu, int oyuncu_1, int rabbit3lac, int rabbit3lac1) {
		if (oyuncu == rabbit3lac && oyuncu_1 == rabbit3lac1) {
			return true;
		} else {
			return false;
		}

	}

	public static boolean isThereARat(int oyuncu, int oyuncu_1, int fare1, int fare1_1, int fare2, int fare2_1) {

		if ((oyuncu == fare1 && oyuncu_1 == fare1_1) || (oyuncu == fare2 && oyuncu_1 == fare2_1)) {
			// fareler 2 havuç alır.
			return true;
		} else {
			return false;
		}
	}

	public static boolean generateAQuestionMines(int sonuc2, int s, int s1) {
		if (sonuc2 == s - s1) {
			return true;
		} else {
			return false;
		}
	}

	public static boolean generateAQuestionTimes(int sonuc3, int s, int s1) {
		if (sonuc3 == s * s1) {
			return true;
		} else {
			return false;
		}

	}

	public static boolean exitHeaven(int oyuncu, int oyuncu_1, int cennet, int cennet_1) {

		if (oyuncu == cennet && oyuncu_1 == cennet_1) {
			return true;
		} else {
			return false;
		}

	}

	public static boolean exitHell(int oyuncu, int oyuncu_1, int hell, int hell_1) {
		if (oyuncu == hell && oyuncu_1 == hell_1) {
			return false;
		} else {
			return true;
		}

	}

	public static boolean generateAQuestionDel(int sonuc4, int s, int s1) {
		if (sonuc4 == s / s1) {
			return true;
		} else {
			return false;
		}

	

}
}
