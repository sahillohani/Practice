package dsa;

import java.util.ArrayList;
import java.util.Arrays;

public class primeNumber {
boolean isPrime;

void checkprime(int num){
int count = 1;
	if(num == 1|| num == 2) { System.out.println("prime number"); }
	else {
		
	}
		for(int i =2;i<num/2;i++) {
			if(num%i==0) {
//				isPrime = false;
			count++;
		}
		}
		if(count>1) {
			System.out.println("prime");
		}
		else System.out.println("notprime");
//			if(num%i==0) {
//				System.out.println("given number " + num + " is not  prime");
////				return false;
//				}}
//		{ System.out.println("given number " + num + " is  prime"); }
				
	
	
	}


static void chprime(int num){
	for(int i = 2;i<num/2;i++) {
		if(num%i==0) {	
	return;
		}
		else {
			System.out.println("prime number");
		}
}}


public static void main(String[] args) {
	primeNumber ob = new primeNumber();
	
	ArrayList<Integer> al = new ArrayList<Integer>(Arrays.asList(10,3,22));
    
	for(Integer in : al) {
//		ob.checkprime(in);
		primeNumber.chprime(in);
	}
	
	
	//	int num = 7;
	
		
//		for(int i = 2; i<num/2;i++) {
//			if(num%i==0) {
//				isPrime=false;
//				
//			}
//			else  isPrime=true;
//			System.out.println(isPrime);
	
	
	

	
	

}}
