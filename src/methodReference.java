import java.util.function.Consumer;
import java.util.function.Function;

public class methodReference {

	
	public static void main(String[] args) {
		
		
		Consumer<String> toUpper = System.out::println;

//		Consumer<String> toUpper1 = (s)->System.out::print;
//		System.out.println(String::toLowerCase
		
//		Function<String,String> toUpper = (s)->s.toUpperCase();
		Function<String,String> toUpperMR = String::toUpperCase;  //using method reference
		
		toUpper.accept("eer");
		System.out.println(toUpperMR.apply("hello"));
		
		
		
	toUpper.accept("yyjhjjkhjk");
		
	}
}
