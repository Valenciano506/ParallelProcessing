package stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class StreamFiltering2 {
   public static void main(String[] args) {
	   
       // 1. Creamos el array con números aleatorios
       int[] nums = new int[10_000_000];

       Arrays.fill(nums, 4);
       nums[0] = 3;
       nums[1] = 3;
       nums[10000] = 3;
       List<Integer> evenNums = Collections.synchronizedList(new ArrayList<>(10_000_000));
       
       // filter data
       Arrays.stream(nums).parallel().forEach(num -> {
    	   
           if(num % 2 == 0) {
               evenNums.add(num);
           }
           
       });
       
       System.out.println(evenNums.size());
       
   }

}
