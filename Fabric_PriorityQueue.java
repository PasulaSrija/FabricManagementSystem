package FabricManagementSystem;



import java.io.BufferedReader;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;




class PremiumFabricHeap {

    String[] heap;
    int size;
    int top;

    // constructor
    public PremiumFabricHeap(int size) {
        this.size = size;
        heap = new String[size];
        top = -1;
    }

    // LOAD DATA FROM FILE
    public void loadFromFile() {

        try {

            BufferedReader br = new BufferedReader(new FileReader("premiumFabric.txt"));
            String line;

            while((line = br.readLine()) != null) {
                insert(line); // load into heap
            }

            br.close();

        } catch(Exception e) {
            System.out.println("No previous premium fabric data found.");
        }
    }

    // SAVE DATA TO FILE
    public void saveToFile() {

        try {

            FileWriter fw = new FileWriter("premiumFabric.txt");

            for(int i = 0; i <= top; i++) {
                fw.write(heap[i] + "\n");
            }

            fw.close();

        } catch(Exception e) {
            System.out.println("Error saving file");
        }
    }

    // insert premium fabric
    public void insert(String fabric) {

        if(top == size - 1) {
            System.out.println("Premium Fabric Store is Full");
            return;
        }

        top++;
        heap[top] = fabric;
        int i = top;

        // heapify up
        while(i > 0 && heap[(i-1)/2].compareToIgnoreCase(heap[i]) < 0) {

            String temp = heap[i];
            heap[i] = heap[(i-1)/2];
            heap[(i-1)/2] = temp;

            i = (i-1)/2;
        }

      

        saveToFile(); // save after insert
    }

    // buy premium fabric
    public void buyFabric() {

        if(top == -1) {
            System.out.println("No Premium Fabric Available");
            return;
        }

        String bought = heap[0];
        heap[0] = heap[top];
        top--;

        int i = 0;

        // heapify down
        while(true) {

            int left = 2*i + 1;
            int right = 2*i + 2;
            int largest = i;

            if(left <= top && heap[left].compareToIgnoreCase(heap[largest]) > 0)
                largest = left;

            if(right <= top && heap[right].compareToIgnoreCase(heap[largest]) > 0)
                largest = right;

            if(largest != i) {

                String temp = heap[i];
                heap[i] = heap[largest];
                heap[largest] = temp;

                i = largest;
            }
            else
                break;
        }

        System.out.println("Purchased Premium Fabric: " + bought);

        saveToFile(); // update file
    }

    // display fabrics
    public void display() {

        if(top == -1) {
            System.out.println("No Premium Fabrics");
            return;
        }

        System.out.println("Premium Fabrics in Heap:");

        for(int i = 0; i <= top; i++) {
            System.out.print(heap[i] + "  ");
        }

        System.out.println();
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

public class Fabric_PriorityQueue{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PremiumFabricHeap pf = new PremiumFabricHeap(20);

        // LOAD PREVIOUS DATA
        pf.loadFromFile();

        int ch;

        do {

            System.out.println("\n1.Add Premium Fabric");
            System.out.println("2.Buy Premium Fabric");
            System.out.println("3.Display Premium Fabrics");
            System.out.println("4.total quantity");
            System.out.println("5.Exit");
            System.out.print("Enter Choice: ");

            ch = sc.nextInt();

            switch(ch) {

                case 1:
                    System.out.print("Enter Fabric Name: ");
                    String fabric = sc.next();
                    pf.insert(fabric);
                    break;

                case 2:
                    pf.buyFabric();
                    break;

                case 3:
                    pf.display();
                    break;

                case 4:
                	pf.totalQuantity();
                	break;
                case 5:
                    System.out.println("Exiting...");
                    pf.remainingQuantity();
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(ch != 5);
    }
}
