package strtjava;

public class Removeswhitespace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "A U T O M A T I O N";
		StringBuilder result = new StringBuilder();
		
		for(char c: str.toCharArray()) {
			if (!Character.isWhitespace(c)) {
				result.append(c);
			}
		}
		
		String Result = str.replaceAll("\\s+","");
		System.out.println(result.toString());
	}

}
