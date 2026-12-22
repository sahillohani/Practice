public class StringMagic {

    /**
     * This method checks if a given string has two consecutive identical characters.
     *
     * @param str The string to check for consecutive duplicates.
     * @return true if the string has consecutive duplicates, false otherwise.
     */
    public static boolean hasConsecutiveDuplicates(String str) {
        System.out.println("this method is running");
        // TODO: Write your code here
     
//  if (str==null || str.isEmpty()) {
//  return false;
//  }

        
        
                for(int i = 0; i<str.length()-1;i++)
            {
                if(str.charAt(i)==str.charAt(i+1))
                {
                	System.out.println("reached in loop");
                    return true;
                }
                
                else {
                
                
            return false;    
            } }
            
                
            public static void main(String[] args) {
		boolean result =		hasConsecutiveDuplicates("World");
		System.out.println(result);
			}
        
    }
