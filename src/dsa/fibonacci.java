package dsa;
//0 1 1 2 3 5 8 
public class fibonacci {
	public static void main(String[] args) {
		
		int first=0;
		int second = 1;
		int next ;
		for(int i = 0; i<7 ; i++) {
			System.out.println(first + " ");
			
			next = first + second;
			first = second;
			second = next;
			 
			
			
		}
	
	
}}



//0 -> 1 -> 0+1 -> 1 + 1 -> 1+ 2 