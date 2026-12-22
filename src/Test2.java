public class Test2 {
 
	
public static void main(String[] args) {
		
	
		
		int [] arr = {7,1,3,4,5,4,3,1};
		
		for(int i =0;i<arr.length;i++)
		{
			int count = 0;
			for(int j=i;j<arr.length;j++)
			{
				if(arr[i] == arr[j])
				{
					count++;
				}
			}	
			boolean flag = true;
			for(int k =0;k<i;k++)
			{
				if(arr[i]==arr[k])
				{
					flag = false;
					break;
				}				
			}			
			if(flag==true)
			{		System.out.println(arr[i]+ " - "+count );
 			} 
		}
				
		}
}
 
 