package recursivealgorithms;

public class RecursiveDivision {
   
   //create an array with size of 1000 elements
   static String[] products = new String[1000];
   static final int MAX_SIZE = 100;
   
   public static void main(String[] args) {
       for (int i = 0; i < products.length; i++) {
           products[i] = "product " + i;
       }
       
       //create the recursive function to handle the data set recursively
       recursiveDivision(products, 0, products.length);
       
   }

   private static void recursiveDivision(String[] products, int left, int right) {
       System.out.println("the range of the sub array is : " + left + " " + right);
       
       //if the sub array is small enough we stop dividing
       if (right - left <= MAX_SIZE) {
           return;
       }
       
       int mid = (left + right) / 2;
       //recursively process the left half
       recursiveDivision(products, left, mid);
       //recursively process the right half
       recursiveDivision(products, mid, right);
   }

}