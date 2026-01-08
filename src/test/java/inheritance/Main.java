package inheritance;


public class Main{
	public static void main(String[] args) {
		
	DemoA demo1 = new DemoA();
	demo1.print();
	}
}
 interface InterfaceDemo {

	 public void print();
	
}

 interface InterfaceDemo2 {

	 public void print();
	
}
 
 class DemoA implements InterfaceDemo, InterfaceDemo2{
	 
	 public void print() {
		 
		 for(int i =0; i<=10;i++) {
			 System.out.println(i);
		 }
	 }
 }
