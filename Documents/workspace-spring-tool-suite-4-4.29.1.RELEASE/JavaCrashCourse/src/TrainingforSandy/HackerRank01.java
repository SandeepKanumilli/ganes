package TrainingforSandy;
import java.util.*;
import java.util.List;
import java.util.Arrays;

public class HackerRank01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a,b,n..........in order");
		int a = s.nextInt();
		int b = s.nextInt();
		int n = s.nextInt();
		ArrayList<Integer> a1 = new ArrayList<Integer>();
		for(int i= 0; i<= n-1; i++)
		{
			for(int j =0 ; j <= i ; j++ )
			{
				a1.add(a + (2^ j) * b );
			}
		}
		System.out.println(a1);
	}

}
