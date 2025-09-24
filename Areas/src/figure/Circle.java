package figure;

public class Circle {

	final private static double  Pi = Math.PI;
	double R;
	
	public static double areaCircle(double ratio)
	{
		double area = (Pi * Math.pow(ratio, 2));	
		return area;
	}
	
}
