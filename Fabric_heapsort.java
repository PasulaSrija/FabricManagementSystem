package FabricManagementSystem;

import java.io.*;
import java.util.*;

// Fabric class
class Fabric2 {
    String name;
    int price;
    int quantity;

    public Fabric2(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String toString() {
        return name + "," + price + "," + quantity;
    }
}

// Heap class (Max Heap)
class FabricHeap {
    Fabric2[] heap = new Fabric2[10];
    int size = 0;

    // Swap
    void swap(int i, int j) {
        Fabric2 temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    // Heapify up
    void heapifyUp(int i) {
        while (i > 0 && heap[i].price > heap[(i - 1) / 2].price) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    // Heapify down
    void heapifyDown(int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < size && heap[left].price > heap[largest].price)
            largest = left;

        if (right < size && heap[right].price > heap[largest].price)
            largest = right;

        if (largest != i) {
            swap(i, largest);
            heapifyDown(largest);
        }
    }

    // Insert (AUTO SAVE)
    void insert(Fabric2 f) {
        if (size == heap.length) {
            System.out.println("Heap full");
            return;
        }

        heap[size] = f;
        heapifyUp(size);
        size++;

        System.out.println("Inserted successfully");
        saveToFile();
    }

    // Delete
    void delete(String name) {
        int index = -1;

        for (int i = 0; i < size; i++) {
            if (heap[i].name.equals(name)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Fabric not found");
            return;
        }

        heap[index] = heap[size - 1];
        size--;

        heapifyDown(index);

        System.out.println("Deleted successfully");
        saveToFile();
    }

    // Display
    void display() {
        for (int i = 0; i < size; i++) {
            System.out.println(heap[i]);
        }
    }

    // Save to file
    void saveToFile() {
        try {
            FileWriter fw = new FileWriter("fabric1.txt");

            for (int i = 0; i < size; i++) {
                fw.write(heap[i].toString() + "\n");
            }

            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

    // Load from file
    void loadFromFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("fabric1.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                insertWithoutSaving(new Fabric2(
                        data[0],
                        Integer.parseInt(data[1]),
                        Integer.parseInt(data[2])
                ));
            }

            br.close();
            System.out.println("Data loaded");
        } catch (Exception e) {
            System.out.println("No previous data");
        }
    }

    // Insert without saving
    void insertWithoutSaving(Fabric2 f) {
        if (size == heap.length) return;

        heap[size] = f;
        heapifyUp(size);
        size++;
    }
}

// Main class with DO-WHILE
public class Fabric_heapsort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FabricHeap h = new FabricHeap();

        h.loadFromFile();

        int ch;

        do {
            System.out.println("\n1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Price: ");
                    int price = sc.nextInt();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    h.insert(new Fabric2(name, price, qty));
                    break;

                case 2:
                    System.out.print("Enter name: ");
                    h.delete(sc.nextLine());
                    break;

                case 3:
                    h.display();
                    break;

                case 4:
                    System.out.println("Exit...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (ch != 4);
    }
}

