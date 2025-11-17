public class NumberListNode {
   protected double data;
   protected NumberListNode next;
   protected NumberListNode previous;

   // Constructs this node with the specified numerical data value. References to
   // the next
   // and previous nodes are assigned null.
   public NumberListNode(double initialData) {
      data = initialData;
      next = null;
      previous = null;
   }

   // Constructs this node with the specified numerical data value, references to
   // the next
   // and previous nodes.
   public NumberListNode(double initialData, NumberListNode nextNode, NumberListNode previousNode) {
      data = initialData;
      next = nextNode;
      previous = previousNode;
   }

   // Returns this node's data.
   public double getData() {
      return data;
   }

   // Sets this node's data.
   public void setData(double newData) {
      data = newData;
   }

   // Gets the reference to the next node.
   public NumberListNode getNext() {
      return next;
   }

   // Sets the reference to the next node.
   public void setNext(NumberListNode newNext) {
      next = newNext;
   }

   // Gets the reference to the previous node.
   public NumberListNode getPrevious() {
      return previous;
   }

   // Sets the reference to the previous node.
   public void setPrevious(NumberListNode newPrevious) {
      previous = newPrevious;
   }
}