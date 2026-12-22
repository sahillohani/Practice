
public class sortingArray {
public static void main(String[] args) {
	
  int arr[] = {23,54,1,31,34};
  System.out.println(arr.length);      //length 5 -- 01234
  
  for(int i = 0;i<arr.length-1;i++) {
	  
	  for(int j = 0; j<arr.length-1;j++) {
		 
		  if(arr[j]>arr[j+1]) {
			  int temp = arr[j];
			  
			  arr[j]=arr[j+1];
			  arr[j+1] = temp;
			  
		  }
	  }
	  
	  }
  for(int x : arr) {
	  System.out.print(x+" ");
  }
  
	
	
}
}
