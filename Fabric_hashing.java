package FabricManagementSystem;


import java.io.*;
import java.util.*;

// Fabric class
class Fabric1 {
    String name;
    int price;
    int quantity;

    public Fabric1(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String toString() {
        return name + "," + price + "," + quantity;
    }
}

// Hash Table class
class FabricHashTable {
    int size = 10;
    Fabric1[] table = new Fabric1[size];

    // Hash Function
    public int hash(String key) {
        int sum = 0;
        for (int i = 0; i < key.length(); i++) {
            sum += key.charAt(i);
        }
        return sum % size;
    }

   
    public void insert(Fabric1 f) {
        int index = hash(f.name);

        while (table[index] != null) {
            index = (index + 1) % size;
        }

        table[index] = f;
        System.out.println("Inserted at index: " + index);

        saveToFile(); 
    }


    public void insertWithoutSaving(Fabric1 f) {
        int index = hash(f.name);

        while (table[index] != null) {
            index = (index + 1) % size;
        }

        table[index] = f;
    }

    // Search
    public void search(String name) {
        int index = hash(name);
        int start = index;

        while (table[index] != null) {
            if (table[index].name.equals(name)) {
                System.out.println("Found: " + table[index]);
                return;
            }
            index = (index + 1) % size;

            if (index == start) break;
        }

        System.out.println("Fabric not found");
    }

    
    public void delete(String name) {
        int index = hash(name);
        int start = index;

        while (table[index] != null) {
            if (table[index].name.equals(name)) {
                table[index] = null;
                System.out.println("Deleted successfully");

                saveToFile(); 
                return;
            }
            index = (index + 1) % size;

            if (index == start) break;
        }

        System.out.println("Fabric not found");
    }

    // Display
    public void display() {
        for (int i = 0; i < size; i++) {
            if (table[i] != null) {
                System.out.println(i + " -> " + table[i]);
            } else {
                System.out.println(i + " -> empty");
            }
        }
    }

    // Save to File (fabric1.txt)
    public void saveToFile() {
        try {
            FileWriter fw = new FileWriter("fabric1.txt");

            for (int i = 0; i < size; i++) {
                if (table[i] != null) {
                    fw.write(table[i].toString() + "\n");
                }
            }

            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

   
    public void loadFromFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("fabric1.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                String name = data[0];
                int price = Integer.parseInt(data[1]);
                int quantity = Integer.parseInt(data[2]);

                insertWithoutSaving(new Fabric1(name, price, quantity)); 
            }

            br.close();
            System.out.println("Data loaded from file");
        } catch (Exception e) {
            System.out.println("No previous data found");
        }
    }
}

// Main Class
public class Fabric_hashing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FabricHashTable h = new FabricHashTable();

        h.loadFromFile();

        int choice;

        do {
            System.out.println("\n--- FABRIC MANAGEMENT SYSTEM ---");
            System.out.println("1. Insert Fabric");
            System.out.println("2. Search Fabric");
            System.out.println("3. Delete Fabric");
            System.out.println("4. Display All");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter price: ");
                    int price = sc.nextInt();

                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();

                    h.insert(new Fabric1(name, price, qty));
                    break;

                case 2:
                    System.out.print("Enter fabric name to search: ");
                    h.search(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Enter fabric name to delete: ");
                    h.delete(sc.nextLine());
                    break;

                case 4:
                    h.display();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);
    }
}
