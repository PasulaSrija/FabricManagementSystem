package FabricManagementSystem;


import java.util.Scanner;




import java.io.*;


class Node{
    String data;
    Node previous;
    Node next;

    public Node(String data){
        this.data=data;
        previous=null;
        next=null;
    }
}

class FabricDLL{

    private Node head=null;
    private Node tail=null;

    // LOAD DATA FROM FILE
    public void loadFromFile(){

        try{
            BufferedReader br=new BufferedReader(new FileReader("fabric.txt"));

            String line;

            while((line=br.readLine())!=null){
                insertAtEnd(line);
            }

            br.close();
        }
        catch(Exception e){
            System.out.println("No previous fabric data found.");
        }
    }

    // SAVE DATA TO FILE
    public void saveToFile(){

        try{
            FileWriter fw=new FileWriter("fabric.txt");

            Node temp=head;

            while(temp!=null){
                fw.write(temp.data+"\n");
                temp=temp.next;
            }

            fw.close();
        }
        catch(Exception e){
            System.out.println("File saving error");
        }
    }

    // Insert Begin
    public void insertAtBegin(String name){

        Node newNode=new Node(name);

        if(head==null){
            head=tail=newNode;
        }
        else{
            newNode.next=head;
            head.previous=newNode;
            head=newNode;
        }

        saveToFile();
    }

    // Insert End
    public void insertAtEnd(String name){

        Node newNode=new Node(name);

        if(tail==null){
            head=tail=newNode;
        }
        else{
            tail.next=newNode;
            newNode.previous=tail;
            tail=newNode;
        }

        saveToFile();
    }

    // Count
    public int count(){

        int count=0;
        Node temp=head;

        while(temp!=null){
            count++;
            temp=temp.next;
        }

        return count;
    }

    // Insert Position
    public void insertAtPosition(String name,int pos){

        int n=count();

        if(pos<1||pos>n+1){
            System.out.println("Invalid position");
            return;
        }

        if(pos==1){
            insertAtBegin(name);
            return;
        }

        if(pos==n+1){
            insertAtEnd(name);
            return;
        }

        Node newNode=new Node(name);
        Node temp=head;

        for(int i=1;i<pos-1;i++){
            temp=temp.next;
        }

        newNode.next=temp.next;
        newNode.previous=temp;
        temp.next.previous=newNode;
        temp.next=newNode;

        saveToFile();
    }

    // Delete Begin
    public void deleteAtBegin(){

        if(head==null){
            System.out.println("List empty");
            return;
        }

        if(head==tail){
            head=tail=null;
        }
        else{
            head=head.next;
            head.previous=null;
        }

        saveToFile();
    }

    // Delete End
    public void deleteAtEnd(){

        if(tail==null){
            System.out.println("List empty");
            return;
        }

        if(head==tail){
            head=tail=null;
        }
        else{
            tail=tail.previous;
            tail.next=null;
        }

        saveToFile();
    }

    // Delete Position
    public void deleteAtPosition(int pos){

        int n=count();

        if(pos<1||pos>n){
            System.out.println("Invalid position");
            return;
        }

        if(pos==1){
            deleteAtBegin();
            return;
        }

        if(pos==n){
            deleteAtEnd();
            return;
        }

        Node temp=head;

        for(int i=1;i<pos;i++){
            temp=temp.next;
        }

        temp.previous.next=temp.next;
        temp.next.previous=temp.previous;

        saveToFile();
    }

    // Display
    public void display(){

        if(head==null){
            System.out.println("List empty");
            return;
        }

        Node temp=head;

        while(temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }

        System.out.println();
    }
}

public class Fabric__DoubleLinkedList {

    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        FabricDLL dll=new FabricDLL();

        // LOAD PREVIOUS DATA
        dll.loadFromFile();

        int ch;

        do{

            System.out.println("\n1.Insert Begin");
            System.out.println("2.Insert End");
            System.out.println("3.Insert Position");
            System.out.println("4.Delete Begin");
            System.out.println("5.Delete End");
            System.out.println("6.Delete Position");
            System.out.println("7.Count");
            System.out.println("8.Display");
            System.out.println("9.Exit");

            System.out.print("Enter choice: ");
            ch=sc.nextInt();

            switch(ch){

                case 1:
                    System.out.print("Enter fabric name: ");
                    dll.insertAtBegin(sc.next());
                    break;

                case 2:
                    System.out.print("Enter fabric name: ");
                    dll.insertAtEnd(sc.next());
                    break;

                case 3:
                    System.out.print("Enter fabric name: ");
                    String name=sc.next();
                    System.out.print("Enter position: ");
                    int pos=sc.nextInt();
                    dll.insertAtPosition(name,pos);
                    break;

                case 4:
                    dll.deleteAtBegin();
                    break;

                case 5:
                    dll.deleteAtEnd();
                    break;

                case 6:
                    System.out.print("Enter position: ");
                    dll.deleteAtPosition(sc.nextInt());
                    break;

                case 7:
                    System.out.println("Total fabrics: "+dll.count());
                    break;

                case 8:
                    dll.display();
                    break;

                case 9:
                    System.out.println("Exiting...");
                    break;
            }

        }while(ch!=9);
    }
}
