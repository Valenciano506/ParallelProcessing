package stream;

import java.util.Arrays;

/*
 *
 * @author Valenciano
 * 11 dic 2026
 */
public class StreamFiltering {
	
	public static void main(String[] args) {
		
		//Creamos el array con números aleatorios
		int[] nums = new int[10_000_000];
						
		Arrays.fill(nums, 3);
		//Filter data
		int total = Arrays.stream(nums).parallel().filter(num -> num % 2 == 0).sum();
		System.out.println(total);
		
	}

}
