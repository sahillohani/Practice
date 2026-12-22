package Collection;

import java.util.Comparator;
import java.util.TreeSet;


class Point implements Comparable
{
	
	int x;
	int y;
	
	public Point(int x, int y){
		
		this.x=x;
		this.y=y;
	}
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}

//	 public int compareTo(Object o)
//  {
//      Point p=(Point)o;
//      if(this.x<p.x)
//          return -1;
//      else if(this.x>p.x)
//          return 1;
//      else
//      {
//      if(this.y<p.y) 
//          return -1;
//      else if(this.y>p.y)
//          return 1;
//      else 
//          return 0;
//      }
//  }

	
	@Override
	public String toString() {
		return "Point [x=" + x + ", y=" + y + "]";
	}


	@Override
	public int compareTo(Object o) {
		 Point p=(Point)o;
	      if(this.x<p.x)
	          {System.out.println(this.x);
	          System.out.println(p.x);

	    	  return -1;}
	      else if(this.x>p.x)
	          return 1;
	      else
	      {
	      if(this.y<p.y) 
	          return -1;
	      else if(this.y>p.y)
	          return 1;
	      else 
	          return 0;
	      }
	
	}
    
	  
	
	
}
public class TreeSetDemo {
public static void main(String[] args) {
	

	TreeSet<Point> ts = new TreeSet<Point>();
    ts.add(new Point(3,5));
    ts.add(new Point(1,2));
    ts.add(new Point(34,12));
    ts.add(new Point(10,12));
    
    System.out.println(ts);
	
	
}	
}
