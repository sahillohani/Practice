
public class ArrayReverse {

	
	public static void main(String[] args) {
		
		
//		int[] age = new int[5];
		String[] age = {"23","23","hello","beye"};
		
		for(int i=0;i<age.length;i++) {
			System.out.println(age[i]);
			
		}
		int size= age.length;
//		System.out.println(size);
		
		for(int i = size-1; i>=0;i--)
		{
			System.out.println(age[i]);
			
		}
	}
}
