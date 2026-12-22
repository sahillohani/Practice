import java.util.HashSet;
import java.util.LinkedHashSet;

public class duplicareElements {
	
	  static void duplicateRemove (String str){
		  
		  LinkedHashSet<Character> set = new LinkedHashSet<>();
		  for(int i = 0;i<str.length();i++) {
		  set.add(str.charAt(i));		  
		  }
		  
		  for(char ch : set) {
			  System.out.print(ch);
		  }
		  
	  }
	  
	  static void duplicateRemove2(String str){
		  char removed[] = null ;
		  int index=0;
		  char[] ch = str.toCharArray();
		  
		  for(int i = 0;i<ch.length;i++) {
			  {
				  
				  for(int j=0;j<i;j++) {
					  {
						  if(ch[j]==ch[i]) {
							  break;
						  }
						  else {
							  removed[index++]=ch[i];
							   
						  }
					  }
				  }
			  }
		    
		  }
	  }  
public static void main(String[] args) {
	
     duplicateRemove("HEELOO");
     
       
       
	
}
}
