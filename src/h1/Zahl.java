package h1;

public class Zahl {
	public boolean even = true;
	public boolean small = true;
	public boolean positiv = true;
	public int num = 0;
	
	public void setEven() {
		if (num % 2 == 0) {
			even = true;
		}else {
			even = false;
		}
	}
	public void setSmall() {
		if (num < 100) {
			small =  true;
		}else {
			small = false;
		}
		
	}
	public void setPositiv() {
		if (num > 0) {
			positiv = true;
		}else {
			positiv = false;
		}
	}
	

}
