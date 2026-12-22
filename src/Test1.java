class Animal {  
    void makeSound() {  
        System.out.println("Generic Animal Sound");  
    }  
}  
class Dog extends Animal {  
    @Override  
    void makeSound() {  
        System.out.println("Bark");  
    }  
}  
class Cat extends Animal {  
    @Override  
    void makeSound() {  
        System.out.println("Meow");  
    }  
}  

// Driver class
public class Test1 {
	public static void main(String args[ ]) {
		Animal obj1 = new Dog();

	Animal obj = new Cat();
	obj.makeSound();
	obj1.makeSound();
	
	}}