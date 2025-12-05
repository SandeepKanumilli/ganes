package TrainingforSandy;

import java.util.*;


public class TrainingforSandy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hello World!!!!!");
		System.out.println(method1());
		ObjectClass.intro();
	}
	
	private static String method1() {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter your name :");
		String name = s.nextLine();
		return " Hello " + name + "!!!!";
		
		
	}

}
