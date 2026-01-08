package inheritance;


class Shape {
	int a;
	int b;
	
	void shapeinfo()
	{
		System.out.println("Enter a no.of side of a side");
		System.out.println(this.a);
		System.out.println(this.b);
	}
}

class area extends Shape{
	
	double pi = 3.14;
	int radius = 4;
	double area;
	
    public void areaofCircle()
   {
	   area = pi*radius*radius;
		
		System.out.println("area of cirle"+" "+ area);
   }
}

class shapearea extends area{
	
	void shape1() {
		
		System.out.println("enter a side value");
		
	}
}


public class InhertinaceExample {

	public static void main(String[] args) {
		
	shapearea side = new shapearea();
	
	
	side.a = 10;
	side.b = 12;
	side.shapeinfo();
	side.areaofCircle();
		
	}

}



	




	
 