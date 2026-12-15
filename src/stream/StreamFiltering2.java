package stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 *
 * @author Valenciano
 * 11 dic 2026
 */
public class StreamFiltering2 {
	
	public static void main(String[] args) {
		
		//Creamos el array con números aleatorios
		int[] nums = new int[10_000_000];
		
		Arrays.fill(nums, 4);
		nums[0] = 3;
		nums[1] = 5;
		nums[2] = 7;
		
		List<Integer> evenNums = new ArrayList<>();
		
		//Filter data
		//int total = Arrays.stream(nums).parallel().forEach(null);
		//System.out.println(total);
		
	}

}
