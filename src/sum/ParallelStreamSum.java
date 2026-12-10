package sum;

import java.util.Arrays;

/*
 * Imperative programming
 * Functional programming
 * Declarative programming
 * @author Valenciano
 * 10 dic 2026
 */
public class ParallelStreamSum {
	
	public static void main(String[] args) {
		
		//Creamos el array con números aleatorios
		int[] nums = new int[10_000_000];
				
		Arrays.fill(nums, 3);
		
		Arrays.stream(nums).sum();
		
	}

}
