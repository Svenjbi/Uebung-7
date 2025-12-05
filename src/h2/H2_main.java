package h2;

import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		int[] a1 = {2, 4, 6, 1};
		int[] b1 = {2, 4, 6, 1};
		
		int[] result = change(a1, b1, 7, 4);
		
		System.out.print("Ergebnis: ");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }

	}
	public static int[] change(int[] a, int[] b, int start, int end) {
		if (end <= start) {
            return Arrays.copyOfRange(a, 0, 0);
		}
		int vergleich = Arrays.compare(a, b);
		
		if (vergleich != 0) {
			return Arrays.copyOfRange(a, 0, a.length);
		}else {
			Arrays.sort(a);
			return Arrays.copyOfRange(a, start, end);
		}
	}
}

