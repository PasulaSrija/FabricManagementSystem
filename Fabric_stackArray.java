package FabricManagementSystem;

//which methods used in this project
//implemented through array
//stack using array
//push  pop  peek  display 
//linear search for searching fabric
//buy fabric
//sorting in alphabetical order using insertion sort
import java.util.Scanner;

import java.io.*;


//class fabric
class fabric{
  String[] arr;
  double price = 150;
  int size;
  int top;

  //constructor
  public fabric(int size){
      this.size = size;
      arr = new String[size];
      top = -1;
  }

  //load fabrics from file
  public void loadFromFile() {
      try {
          FileReader fr = new FileReader("fabric.txt");
          BufferedReader br = new BufferedReader(fr);

          String line;
          while((line = br.readLine()) != null){
              addFabric(line);
          }

          br.close();
      }
      catch(Exception e){
          System.out.println("No previous data found.");
      }
  }

  //save fabrics to file
  public void saveToFile() {
      try {
          FileWriter fw = new FileWriter("fabric.txt");

          for(int i=0;i<=top;i++){
              fw.write(arr[i] + "\n");
          }

          fw.close();
      }
      catch(Exception e){
          System.out.println("Error saving file.");
      }
  }

  //add fabric
  public void addFabric(String fabric){
      if(top == size-1){
          System.out.println("**Store is full**");
          return;
      }

      arr[++top] = fabric;
      
      saveToFile();
  }

  //buy fabric
  public void buyFabric(double length){
      if(top == -1){
          System.out.println("**Store empty**");
          return;
      }

      double cost = length * price;
      System.out.println("Total cost: " + cost);

      System.out.println("Purchased fabric: " + arr[top--]);

      saveToFile();
      
  }

  //remove fabric
  public void removeFabric(){
      if(top == -1){
          System.out.println("Store empty");
          return;
      }

      System.out.println("Removed fabric: " + arr[top--]);

      saveToFile();
      
     
  }

  //peek
  public void peek(){
      if(top == -1){
          System.out.println("Store empty");
          return;
      }

      System.out.println("Top fabric: " + arr[top]);
  }

  //search
  public void searchFabric(String key){

      for(int i=0;i<=top;i++){
          if(arr[i].equalsIgnoreCase(key)){
              System.out.println("Fabric found at position " + i);
              return;
          }
      }

      System.out.println("Fabric not found");
  }

  //display
  public void display(){
      if(top==-1){
          System.out.println("Store empty");
          return;
      }

      System.out.println("Available Fabrics:");

      for(int i=top;i>=0;i--){
          System.out.print(arr[i]+" -> ");
      }
      System.out.println();
  }
  

  //sorting
  public void sortFabrics(){

      for(int i=1;i<=top;i++){
          String key=arr[i];
          int j=i-1;

          while(j>=0 && arr[j].compareToIgnoreCase(key)>0){
              arr[j+1]=arr[j];
              j--;
          }

          arr[j+1]=key;
      }

      System.out.println("Fabrics sorted");
      saveToFile();
  }

  //TOTAL QUANTITY
  public void totalQuantity(){
      System.out.println("Total Fabrics in Store: " + (top + 1));
  }

//REMAINING QUANTITY
  public void remainingQuantity(){
      System.out.println("Remaining Fabrics: " + (top + 1));
  }

}


//main class
public class Fabric_stackArray{

  public static void main(String[] args){

      Scanner sc=new Scanner(System.in);

      fabric f=new fabric(20);

      //load previous fabrics
      f.loadFromFile();

      int ch;

      do{
          System.out.println("\n1.Add Fabric");
          System.out.println("2.Remove Fabric");
          System.out.println("3.Peek");
          System.out.println("4.Display");
          System.out.println("5.Buy Fabric");
          System.out.println("6.Search Fabric");
          System.out.println("7.Sort");
          System.out.println("8.Total Quantity");
          System.out.println("9.Exit");

          System.out.print("Enter choice: ");
          ch=sc.nextInt();

          switch(ch){

              case 1:
                  System.out.print("Enter fabric name: ");
                  String name=sc.next();
                  f.addFabric(name);
                  break;

              case 2:
                  f.removeFabric();
                  break;

              case 3:
                  f.peek();
                  break;

              case 4:
                  f.display();
                  break;

              case 5:
                  System.out.print("Enter length in meters: ");
                  double length=sc.nextDouble();
                  f.buyFabric(length);
                  break;

              case 6:
                  System.out.print("Enter fabric to search: ");
                  String key=sc.next();
                  f.searchFabric(key);
                  break;

              case 7:
                  f.sortFabrics();
                  break;

              case 8:
                  f.totalQuantity();
                  break;

              case 9:
                  System.out.println("Exiting...");
                  f.remainingQuantity(); 
                  break;
          }

      }while(ch!=9);
  }
}
