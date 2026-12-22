package dsa;

public class swapVariables {
public static void main(String[] args) {
	int a = 10; int b=20;
	int c;
	
	c=a;
   a=b;
   b= c;
   System.out.println(c + " " + b + " " + a);
	

  int d = 15 ; int e = 25 ;
   
  e= d+e;
  d=e-d;
  e=e-d;
  System.out.println(e + " " + d);
  
}
}
