package TrainingforSandy;

//Count occurrences of characters using HashMap

//Remove duplicates from an ArrayList

//Find the first non-repeating character in a string

import java.util.*;
import java.util.Collections;
public class Hashmaptesting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println(charCount("aaanfiwwwwfnwowww"));
		arraylist_testing();

	}
	// Removing duplicates from ArrayList
	public static int arraylist_testing()
	{
		ArrayList<Integer> a1 = new ArrayList<>();
		System.out.println("Enter an array list.......");
		Scanner s = new Scanner(System.in);
		for(int i=0 ; i<= 9 ; i++)
		{
			a1.add(s.nextInt());
		}
		Collections.sort(a1);
		
		int[] temp = new int[a1.size()];
		for(int i = 0; i <= a1.size()-1; i++)
		{
			if(Arrays.asList(temp).contains(a1.get(i)))
			{
				System.out.println(a1.get(i));
			}
			else
			{
				temp[i]=a1.get(i);
			}
		}
			
		
		System.out.println(a1.get(3));
		System.out.println(a1);
		return 0;
	}
	public static HashMap<String, Integer> charCount(String x)
	{
		String[] a = x.split("");
		HashMap<String, Integer> spells = new HashMap<>();
		
		for(int i = 0; i <= a.length-1 ;i++ )
		{
			if(spells.containsKey(a[i]))
			{
				spells.put(a[i] ,spells.get(a[i]) + 1 );
			}
			else
			{
				spells.put(a[i], 1);
			}
		}
		return spells;
	}

}
