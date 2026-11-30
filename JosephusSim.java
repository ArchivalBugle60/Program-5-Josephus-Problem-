import java.util.*;
import java.io.*;

public class JosephusSim {
   private PersonNode front;      // a PersonNode pointer that tracks first node in the list
   private int size;              // the number of people in the circle
   private int eliminationCount;  // the number to count to for elimination       

   public JosephusSim(String fileName) {
      try {
         // load names from the file in order, generating a singly linked list of PersonNodes
         Scanner file = new Scanner(new File(fileName));
         while (file.hasNextLine()) {
            String str = file.nextLine();
            add(str);
         }
         
         // make the ring circular by attaching last node's next to front
         PersonNode cur = front;
         while (cur.next != null) {
            cur = cur.next;
            
         }
         cur.next=front;
         // generate, print, and save the random elimination count
         Random r = new Random();
         eliminationCount = r.nextInt(size/2) +1;
         System.out.println("=== Elimination count is " + eliminationCount + " ===");
         
         

      } catch (FileNotFoundException e) {
         System.out.println("Something went wrong with " + fileName);
      }
   }
   
   // optional helper method for constructing the circle
   private void add(String val) {
      PersonNode newNode = new PersonNode(val);
      if (front == null) {
         front = newNode;
      }else {
         PersonNode cur = front;
         while (cur.next != null) {
            cur = cur.next;
         }
         cur.next = newNode;
      }
      size++;
   }
   
   public void eliminate() {
      if(size ==1) {
         return;
      }
      // count to the elimination count
      PersonNode cur = front;
      PersonNode prev = front;
      while (prev.next!= front) {
         prev = prev.next;
      }
      
      
      for (int i = 1; i < eliminationCount ;i++ ) {
         prev = cur;
         cur = cur.next;
      }
      // print who will be eliminated
      System.out.println(cur.name + " eliminated!");
      // eliminate the person and update "front" of the circle and size
      prev.next = cur.next;
      front = cur.next;
      size--;
   }
   
   public boolean isOver() {
      // check if there's only one person left in the circle
      return size==1;
   }
   
   public String toString() {
      if (size ==1) {
         return "Last survivor: " + front.name;
      }
      String res = "";
      PersonNode cur = front;
      for (int i = 0; i < size; i++) {
         res = res +cur.name + " ";
         cur = cur.next;
      }
      return res;
   }





}



