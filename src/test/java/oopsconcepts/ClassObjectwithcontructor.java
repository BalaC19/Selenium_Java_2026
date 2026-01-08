package oopsconcepts;

class Pen{
	
	String color;
	String type; // ball, gel, ink 
	
	public void Peninfo() {
		System.out.println("Pen is writing");
		System.out.println(this.color);
		System.out.println(this.type);
		/* constructor
		 * 1. class name equal to contructor name
		 * 2. contructor will not return type
		 * 3. contructor will be called only one time.
		 */
	}
		Pen(String Color, String Type)
		{
			this.color = Color;
			this.type = Type;
		}

	}

public class ClassObjectwithcontructor {
	public static void main (String[]args) {
	// object creation
	Pen p1 = new Pen("Blue", "gel");
	p1.Peninfo();
	
	}
}
