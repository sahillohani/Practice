package Collection;

public class Movie implements Comparable<Movie>{
	
	
private int releaseYear;
private String name;
private int rating;
public int getReleaseYear() {
	return releaseYear;
}

public Movie(int releaseYear, String name, int rating) {
	super();
	this.releaseYear = releaseYear;
	this.name = name;
	this.rating = rating;
}

public void setReleaseYear(int releaseYear) {
	this.releaseYear = releaseYear;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getRating() {
	return rating;
}
public void setRating(int rating) {
	this.rating = rating;
}

@Override
public int compareTo(Movie ob) {
	// TODO Auto-generated method stub
	
	if(ob.rating > this.rating)
	{
		return 1;
	}
	return -1;
}

@Override
public String toString() {
	return "Movie [releaseYear=" + releaseYear + ", name=" + name + ", rating=" + rating + "]";
}

}
