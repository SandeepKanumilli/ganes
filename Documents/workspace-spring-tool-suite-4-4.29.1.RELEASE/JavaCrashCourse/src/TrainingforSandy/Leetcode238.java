package TrainingforSandy;

import java.util.*;
import java.util.Arrays;


//Product of a list
//Input: nums = [1,2,3,4]
// Output: [24,12,8,6]

public class Leetcode238 {
	
	public static void main( String[] args)
	{
		Scanner s = new Scanner(System.in);
		System.out.println("enter an array of size 9");
		int[] ar1 = new int[9];
		for(int i = 0 ;i<=9-1; i++)
		{
			ar1[i] = s.nextInt();
		}
		
		int[] left = new int[9];
		int rp = 1;
		for(int i = 0; i <= 9-1; i++ )
		{
			if(i==0)
			{
				left[i] = rp;
			}
			else
			{
				left[i] = rp * ar1[i-1];
				rp = left[i];
			}
		}
		int[] right = new int[9];
		int sp =1;
		for(int j = 9-1 ; j >=0 ; j--)
		{
			   if(j == 8)
			   {
				   right[j] = 1;
			   }
			   else{
				   
				   right[j] = sp * ar1[j+1];
				   sp = right[j];
			   }
		}
		
		System.out.println("Left array.....    : " + Arrays.toString(left));
		System.out.println();
		
		System.out.println("right array.....    : " + Arrays.toString(right));
		System.out.println();
		
		int[] pd = new int[9];
		for(int i = 0; i<= 8 ; i++)
		{
			pd[i] = left[i] * right[i];
		}
		System.out.println("Product of list......" + Arrays.toString(pd));
	}
	

}
