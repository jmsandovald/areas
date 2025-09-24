package figure;

public class Rectangle extends Polygon{

	Rectangle(int Base, int Heihgt) {
		super(Base, Heihgt);
	}

	public static int rectangleArea(int Base, int Height)
	{
		int area =(Base * Height); 		
		return area;
	}
}
