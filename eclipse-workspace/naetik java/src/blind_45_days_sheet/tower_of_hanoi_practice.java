package blind_45_days_sheet;

public class tower_of_hanoi_practice {
	public static void main(String[] args) {
		int n = 3;
		TOH(n, 'A', 'B', 'C');
	}

	public static void TOH(int n, char src, char aux, char des) {
		if (n == 1) {
			System.out.println("Move Disk 1 from " + src + " to " + des);
			return;
		}
		TOH(n - 1, src, aux, des);
		System.out.println("Move Disk " + n + " from " + src + " to " + des);
		TOH(n - 1, aux, des, src);
	}

}
