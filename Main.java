import java.util.Scanner;
import java.io.PrintWriter;

public class Main {
   public static void main(String[] args) {
      boolean includeRemovals = true;

      // Numbers to insert during first loop:
      double[] numbersToInsert = {
         77.75, 15.25, -4.25, 63.5, 18.25, -3.5
      };

      // Insert each value and show the sorted list's contents after each insertion
      SortedNumberList list = new SortedNumberList();

      for (double number : numbersToInsert) {
         System.out.print("List after inserting " + number + ": ");
         list.insert(number);
         list.print(System.out);
      }

      if (includeRemovals) {
         System.out.println();

         double[] numbersToRemove = {
            77.75, // List's last element
            -4.25, // List's first element
            18.25, // Neither first nor last element

            // Remaining elements:
            15.25, 63.5, -3.5
         };

         // Remove numbers
         for (double toRemove : numbersToRemove) {
            System.out.print("List after removing " + toRemove + ": ");
            list.remove(toRemove);
            list.print(System.out);
         }
      }
   }
}
