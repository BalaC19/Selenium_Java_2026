package testNGConcepts;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardSoftAssertions {
	
//	@Test
	@Test
	void test_hardAssertion() {
		
		// limitation: in hard assertion if validation fails then remaining statements or code will not execute or exist
		// but most of the assertion validations will be end the end of method
		System.out.println("testing");
		System.out.println("testing1");
		
		
		AssertJUnit.assertEquals(1,2);
		
		System.out.println("testing2");
		System.out.println("testing3");
	}
		
	@Test
	void test_SoftAssertion() {
		
		// soft assertions need to create object of prefdefined SoftAssert class.
		System.out.println("testing");
		System.out.println("testing1");
		
		SoftAssert sa = new SoftAssert();
		
		
		AssertJUnit.assertEquals(1,2);
		
		System.out.println("testing2");
		System.out.println("testing3");
		
		sa.assertAll(); // end of method madatory method in soft Assertion, otherwise assert validation always shows as pass.
	
		
	}

}
