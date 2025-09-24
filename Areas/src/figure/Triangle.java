package figure;

public class Triangle extends Polygon{

	Triangle(int Base, int Heihgt) {
		super(Base, Heihgt);
		// TODO Auto-generated constructor stub
	}
	
	static public int areaTriangle(int Base, int Height)
	{
		int area = (Base * Height)/2;
		return area;
	}
}
