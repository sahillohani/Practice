
public class exmmm {
public static void main(String[] args) {
	int num =68 ;
	boolean istwopower = false
			;
	for(int i = 1; i<num;i++) {
		if(Math.pow(2, i)==num) {
//			System.out.println("in power of two");
			istwopower=true;
			
			break;
		}

		
	}
	
	if(istwopower== true) {
		System.out.println("true");
		
	}
	else 
		System.out.println("false");
	
	
}
}
