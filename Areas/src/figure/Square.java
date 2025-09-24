package figure;

public class Square extends Polygon {

	Square(int Base) {
		super(Base, Base);
		// TODO Auto-generated constructor stub
	}

	public static int AreaSquare(int Base)
	{
		int area = (Base * Base); 		
		return area;
	}
	
}
