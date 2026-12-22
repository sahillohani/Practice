package dsa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Movie implements Comparable<Movie>{
    private String name; 
    private double rating;
    private int year;
	public Movie(String name, double rating, int year) {
		super();
		this.name = name;
		this.rating = rating;
		this.year = year;
	} 
	
	

public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public double getRating() {
		return rating;
	}


	public void setRating(double rating) {
		this.rating = rating;
	}


	public int getYear() {
		return year;
	}


	public void setYear(int year) {
		this.year = year;
	}

	static Comparator<Movie> cmp = new Comparator<Movie>() {
		
		@Override
		public int compare(Movie o1, Movie o2) {
			return o1.year-o2.year;
//			return 0;
		}
	}	;

@Override
public int compareTo(Movie o) {
	// TODO Auto-generated method stub
//	return this.year-o.year;
	return Integer.compare(this.year, o.year);
}
    public static void main(String[] args) {
    	ArrayList<Movie> l = new ArrayList<>();
        l.add(new Movie("Star Wars", 8.7, 1997));
        l.add(new Movie("Empire Strikes Back", 8.8, 1999
        		));
        l.add(new Movie("Return of the Jedi", 8.4, 1983));
//	Collections.sort(l);
        Collections.sort(l,cmp);
	 for (Movie m : l) {
         System.out.println(m.getName() + " " + m.getRating() + " " + m.getYear());
     }
}
}