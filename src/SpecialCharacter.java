import java.util.regex.Pattern;

public class SpecialCharacter {
public static void main(String[] args) {
	
	
	String s = "Rah$@l)!rf";
	
	int count = 0;
	for(int i = 0;i<s.length();i++) {
		
if( !Character.isDigit(s.charAt(i)) && !Character.isLetter(s.charAt(i)) )
				{
			count++;
				}
	}
if(count == 0) {
	System.out.println("no speacial char");
}
else
{
	System.out.println(count);
}


Pattern pattern = Pattern.compile("[^a-zA-Z0-9\\s]");
  pattern.matcher(s);
//long number = pattern.matcher(s).results().count();



	}

			
			
}
	
	

