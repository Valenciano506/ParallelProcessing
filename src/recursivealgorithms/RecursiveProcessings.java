package recursivealgorithms;

import java.util.ArrayList;

public class RecursiveProcessings {
   
   static int[] nums = {1, 2, 3, 4, 5};
   
   public static void main(String[] args) {
       ArrayList<Object> objs = new ArrayList<>(5);
       objs.add(null);
       System.out.println(nums[0]);
       System.out.println(objs.get(0));
       
       System.out.println(nums[0]);
       System.out.println(nums[1]);
       System.out.println(nums[2]);
       System.out.println(nums[3]);
       System.out.println(nums[4]);
       
       for (int i = 1; i < nums.length + 1; i++) {
           ++nums[i - 1];
           //nums[i - 1] = nums[i - 1] + 1;
           System.out.println("values from loop " + nums[i - 1]);
       }
       
       increment(1);
       
   }

   private static void increment(int i) {
       if (i > nums.length) {
           return;
       }
       ++nums[i - 1];
       System.out.println("values from recursion " + nums[i - 1]);
       increment(i + 1);
   }
   

}
