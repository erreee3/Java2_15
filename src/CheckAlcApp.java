import java.util.Scanner;

public class CheckAlcApp {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		ServiceCheck drinkCheck = new ServiceCheck();

		String title = drinkCheck.printTitle();
		System.out.println(title);

		System.out.print("生まれた西暦を入力してください：");
		int year = scanner.nextInt();
		scanner.nextLine();

		int age = drinkCheck.ageCalc(year);
		System.out.println("今年は " + age + " 歳になる年です。");

		System.out.print("本日、運転をしていますか？（はい:Y / いいえ:N）：");
		String driver = scanner.nextLine();

		boolean alcServe = drinkCheck.lastCheck(age, driver);

		if (alcServe) {
			System.out.println("アルコール飲料の提供ができます。");
		} else {
			System.out.println("ソフトドリンクのみ提供ができます。");
		}

		scanner.close();
	}
}
