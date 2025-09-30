package week3.day1;

import java.util.Arrays;

public class PrintDuplicates {

	public static void main(String[] args) {
		
		
		// TODO Auto-generated method stub
		
		
		int Num[]= {2, 5, 7, 7, 5, 9, 2, 3};
		Arrays.sort(Num);
		int length=Num.length ;
		
		System.out.println("Duplicate number are");
		
		for(int i=0; i<Num.length; i++) {
			
			//nested for loop 
			for (int j = i+1; j < Num.length; j++) {
				
				if (Num[i]==Num[j])	{
					
					System.out.println(Num[i]);
				}
				
				
			}
			
		
		
		
		}

	}

}



String str[]= {a,b,c,c,d}

