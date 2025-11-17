public class SortedNumberList extends NumberList {

   // Optional: Add any desired private methods here
   

   // Inserts the number into the list in the correct position such that the
   // list remains sorted in ascending order.
   public void insert(double number) {
      // TODO: Type your code here
      NumberListNode newNode = new NumberListNode(number);
      if (head == null) {
         head = tail = newNode;
         return;
      }

      NumberListNode current = head;
      while ( current != null && current.data < number) {
         current = current.next;
      }

      if (current == head) {
         newNode.next = head;
         head.previous = newNode;
         head = newNode;
      } else if (current == null) {
         tail.next = newNode;
         newNode.previous = tail;
         tail = newNode;
      } else {
         NumberListNode prev = current.previous;
         prev.next = newNode;
         newNode.previous = prev;
         newNode.next = current;
         current.previous = newNode;
      }

   }

   // Removes the node with the specified number value from the list. Returns
   // true if the node is found and removed, false otherwise.
   public boolean remove(double number) {
      // TODO: Type your code here
      if (head == null) {
         return false;
      }

      NumberListNode current = head;
      while (current != null && current.data != number) {
         current = current.next;
      }

      if (current == null) {
         return false;
      }

      if (current == head && current == tail) {
         head = tail = null;
      } else if (current == head) {
         head = head.next;
         if (head != null) head.previous = null;
      } else if (current == tail) {
         tail = tail.previous;
         if (tail != null) tail.next = null;
      } else {
         current.previous.next = current.next;
         current.next.previous = current.previous;
      }

      return true;
   }
}
