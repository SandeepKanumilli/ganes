package TrainingforSandy;


import java.util.*;
import java.util.Collection;
public class DataStructuresandSyntax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Arrays
		int[] Arrays = new int[5];
		// no builtin functions
		
		String[] S1 = new String[5];
		// same way we can declare an Data type array we want like Char, String, float
		
		int[][] darray = new int[2][2]; //2d array
		
		// ArrayList
		
		ArrayList<Integer> a1 = new ArrayList<>();
		//We can change ArrayList type like Integer,or Char, String
		
		ArrayList<Integer> a2 = new ArrayList<>();
		
		LinkedList<Integer> l1 = new LinkedList<>();
		l1.add(1);
		 
		Set<String> s1 = new HashSet<>();
		
		TreeSet<Integer> t1 = new TreeSet<>();
		
		Stack<Integer> s3 = new Stack<>();
		
		
		HashMap<String,Integer> h3 = new HashMap<String,Integer>();
		h3.put("Sandeep", 25);
		h3.get("Sandeep");
		
		
		String t = "Sandeep";
		System.out.println( t + " : Please enter a string fpor char count");
		Scanner s = new Scanner(System.in);
		String name = s.next();
		//System.out.println(name[0]);
		
		HashMap<Character , Integer> h4 = new HashMap<>();
		for(int i =0; i <= name.length() -1; i++)
		{
			if(h4.containsKey(name.charAt(i)))
			{
				h4.put(name.charAt(i), (h4.get(name.charAt(i)) +1));
			}
			else
			{
				h4.put(name.charAt(i), 1);
			}
		}
		
		System.out.println(h4.toString());
	}

}
