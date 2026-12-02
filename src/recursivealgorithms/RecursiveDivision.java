package recursivealgorithms;

/*
 *
 * @author Valenciano
 * 2 dic 2026
 */
public class RecursiveDivision {
	
	public static void main(String[] args) {
		
		//Create an array with size of 1000 elements
		String[] products = new String[1000];
		
		for (int i = 0; i < products.length; i++) {
			
		}
		
		//Create the recursive function to handle the data set recursively
		recursiveDivision(products, 0, products.length);
		
	}

	private static void recursiveDivision(String[] products, int left, int right) {
		System.out.println("The range of the sub array is: " + left + " " + right);
		
		recursiveDivision(products, left, right);
		
		recursiveDivision(products, left, right);
	}

}
