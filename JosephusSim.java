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
         eliminationCount = r.nextInt(size/2) +1;;
         System.out.println("=== Elimination count is " + elimCount + " ===");
         
         

      } catch (FileNotFoundException e) {
         System.out.println("Something went wrong with " + fileName);
      }
   }

   
   // optional helper method for constructing the circle
   private void add(String val) {
   }
   
   public void eliminate() {
      // count to the elimination count
      
      // print who will be eliminated
      
      // eliminate the person and update "front" of the circle and size

   }
   
   public boolean isOver() {
      // check if there's only one person left in the circle
      return size==1;
   }
   
   public String toString() {
      // if there's only one person left, print them as the last survivor
      
      // if many, print survivors (watch out for infinite loop since list is circular)

      return "";
   }





}



// i only worked on isOver(), this project is incomplete for now, i will work on it 
