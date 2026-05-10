package com.examly;
import java.util.*;


public class Main
{
    private static Map<String,Book>LM = new HashMap<>();    
    public static void manageLibrary(){
        Scanner sc= new Scanner(System.in);
        Map<String,Book>LM = new HashMap<>();
        System.out.println("Enter choice:");
            System.out.println("1. Add Book");
            System.out.println("2. Display All");
            System.out.println("3. Update Copies");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");
        while (true)
        {

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("Enter Book ID: ");
                    String bookId= sc.nextLine();
                    if (bookId.isBlank() || bookId.isEmpty()){
                        System.out.println("Invalid Book ID!");
                        break;
                    }
                    
                    System.out.println("Enter Title: ");
                    String title = sc.nextLine();
                    if (title.isBlank() || title.isEmpty()){
                        System.out.println("Invalid book details!");
                        break;
                    }
                    System.out.println("Enter Author: ");
                    String author = sc.nextLine();
                    if (author.isBlank() || author.isEmpty()){
                        System.out.println("Invalid book details!");
                        break;
                    }
                    System.out.println("Enter Availabe Copies: ");
                    int availableCopies = Integer.parseInt(sc.nextLine());
                    if (availableCopies<0){
                        System.out.println("Invalid number of copies!");
                        break;
                    }
                    Book b =new Book(title,author,availableCopies);
                    LM.put(bookId,b);
                    break;
                case 2:
                    LM.forEach((k,v)->v.display(k));
                    break;
                case 3:
                    System.out.println("Enter Book ID to update: ");
                    String id = sc.nextLine();
                    if (!LM.containsKey(id)){
                        System.out.println("Book not found.");
                        break;
                    }
                    else{
                        System.out.println("Enter new available copies: ");
                        int newcopies = Integer.parseInt(sc.nextLine());
                        if (newcopies<0){
                            System.out.println("Invalid update value!");
                            break;
                        }
                        Book obj = LM.get(id);
                        obj.setAvailableCopies(newcopies);
                    }
                    break;
                case 4:
                    System.out.println("Enter Book ID to remove: ");
                    String idnew = sc.nextLine();
                    if (!LM.containsKey(idnew)){
                        System.out.println("Book not found.");
                        break;
                    }
                    else{
                        LM.remove(idnew);
                        System.out.println("Book removed!");
                    }
                    break;
                case 5:
                    return;

                default:
                    
                    break;
            }
        }

    }         
    public static void main(String[] args) {
        manageLibrary();
        


        
    }
}
