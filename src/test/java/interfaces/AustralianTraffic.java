package interfaces;

public class AustralianTraffic implements CentralTraffic, ContinentalTraffic {

	public static void main(String[] args) {

		// create object of interface
//		CentralTraffic ab = new CentralTraffic() {
//			
//			@Override
//			public void green() {
//				
//				
//			}
//
//			@Override
//			public void red() {
//				
//				
//			}
//
//			@Override
//			public void yellow() {
//				
//				
//			}
//		};
		
		// object creation
		CentralTraffic a = new AustralianTraffic();
		// a.yellow();
		// a.green();
		a.red();

		AustralianTraffic at = new AustralianTraffic();

		//at.Greenline();
		// at.yellow();

		ContinentalTraffic ct = new AustralianTraffic();
		ct.Trainsymbol();

	}

	public void Trainsymbol() {
		System.out.println("stop when train arrives");
		}

	@Override
	public void green() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void red() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void yellow() {
		// TODO Auto-generated method stub
		
	}

//	@Override
//	public void green() {
//		System.out.println("Go green implementation");
//
//	}
//
//	public void Greenline() {
//
//		System.out.println("move freely");
//	}
//
//	@Override
//	public void red() {
//		System.out.println("red Stop implementation");
//	}
//
//	@Override
//	public void yellow() {
//		System.out.println("Alert Yellow implementation");
//
//	}

}
