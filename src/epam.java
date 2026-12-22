
public class epam {
public static void main(String[] args) {
//	Given an integer array and a number K, calculate the 
//	sum of the current element and the previous K-1 elements.
	
	 
	 
	 int[] arr = {5,23,53,24,75,1,34};
	 int k =4;
	 int sum = 0;
	 for(int i=0;i<k;i++) {
		 sum = sum+arr[i];
		 
	 }
	 System.out.println(sum);
	 
	
}
}
