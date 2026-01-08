package strtjava;

public class Removewhitespaces {

	public static void main(String[] args) {
		
		String a = "A u t o m a t i o n";
		
		a = a.replaceAll("\\s","");
		
		System.out.println(a);

	}

}
