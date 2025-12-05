package h3;

public class H3_main {

	public static void main(String[] args) {
		
		Mensch person = new Mensch();
		
		person.setName("Sven");
		person.setGebJahr(2006);
		person.setAlter();
		
		System.out.println("Name: " + person.getName());
		System.out.println("Geburtsjahr: " + person.getGebJahr());
		System.out.println("Alter: " + person.getAlter());
		

	}

}
