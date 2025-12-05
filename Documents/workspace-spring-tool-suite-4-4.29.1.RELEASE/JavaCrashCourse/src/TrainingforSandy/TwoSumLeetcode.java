package TrainingforSandy;

import java.util.*;
import java.util.LinkedList;


public class TwoSumLeetcode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer> l1 = new LinkedList<>();
		LinkedList<Integer> l2 = new LinkedList<>();
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a first list");
		for(int i=0 ; i<=3;i++)
		{
			l1.add(s.nextInt());
		}
		System.out.println("Enter a second List");
		for(int i =0 ; i<=3 ; i++)
		{
			l2.add(s.nextInt());
		}
		
		String a  = "";
		String b = "";
		
		for(int i =0 ; i<=3 ; i++)
		{
			a = a + l1.removeLast();
			b = b + l2.removeLast();
		}
		
		
		int sum = Integer.valueOf(a) + Integer.valueOf(b);
		
		
		System.out.println("Integer sum value of: " + a + b  + " = "+ sum );
	}

}
