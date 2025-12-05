package h1;

public class H1_main {

	public static void main(String[] args) {
		Zahl meineZahl = new Zahl();
		meineZahl.num = -101;
		
		meineZahl.setEven();
		meineZahl.setPositiv();
		meineZahl.setSmall();
		
		System.out.println("Zahl: " + meineZahl.num);
		System.out.println("Ist gerade: " + meineZahl.even);
		System.out.println("Ist positiv: " + meineZahl.positiv);
		System.out.println("Ist klein: " + meineZahl.small);
		
		

	}

}
