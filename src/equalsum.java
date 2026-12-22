import java.util.ArrayList;
import java.util.List;

public class equalsum {
public static void main(String[] args) {
	int[] arr = new int[]{6, 4, 3, 2, 1, 7};

	int[] arr1 = {6, 4, 3, 2, 1, 7};
	List<int[]> storedPairs = new ArrayList<>();

			 
	for(int i = 0 ; i<arr.length;i++) {
		for(int j=0;j<arr.length;j++) {
			if((arr[i]+arr[j])==9){
				System.out.println(arr[i]+ " " + arr[j]);
				storedPairs.add(new int[]{arr[i], arr[j]});
			}
		}System.out.println(storedPairs);
	}
	
	
}}
