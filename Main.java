import java.util.*;
class Book{
    int id;
    String name;
    boolean isIssued;

    Book(int id, String name){
        this.id = id;
        this.name = name;
        this.isIssued = false;
    }
    void display(){
        System.out.println(id + " " + name + " " + (isIssued ? "Issued" : "Available"));
    }
}
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books =  new ArrayList<>();
        int choice;
        do { 
            System.out.println("\n====== LIBRARY SYSTEM ======");
            System.out.println("\n1. Add Books:");
            System.out.println("2. Display Books:");
            System.out.println("3. Issue Book:");
            System.out.println("4. Return Book:");
            System.out.println("5. Search Book:");
            System.out.println("6. Exit");
            System.out.print("Enter Choice:"+ " ");
            choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.print("Enter the Book ID:" + " ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter the Book Name:" + " ");
                    String name = sc.nextLine();

                    books.add(new Book(id, name));
                    System.out.println("Book Added!");
                    break;
                
                case 2:
                    if(books.isEmpty()){
                        System.out.println("No Book Available");
                    }else{
                        for(Book b: books){
                            b.display();
                        }
                    }
                    break;
                
                case 3:
                    if(books.isEmpty()){
                        System.out.println("No Book Available");
                        break;
                    }
                    System.out.println("Enter the Book ID to issue:");
                    int issueId = sc.nextInt();
                    boolean found = false;

                    for(Book b : books){
                        if(b.id == issueId){
                            found = true;
                            if(b.isIssued){
                                System.out.println("Book already issued ❌");
                            } else {
                                b.isIssued = true;
                                System.out.println("Book issued successfully ✅");
                            }
                            break;
                        }
                    }
                    if(!found){
                        System.out.println("Book Not Found ❌");
                    }
                    break;

                
                case 4:
                    if(books.isEmpty()){
                        System.out.println("No Books Available");
                        break;
                    }
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    boolean foundReturn = false;

                    for(Book b : books){
                        if(b.id == returnId){
                            foundReturn = true;
                            if(!b.isIssued){
                                System.out.println("Book already returned ❌");
                            }else{
                                b.isIssued = false;
                                System.out.println("Book returned successfully ✅");
                            }
                            break;
                        }
                        
                    }
                    if(!foundReturn){
                        System.out.println("Book not found ❌");
                    }
                    break;
                
                case 5:
                    if(books.isEmpty()){
                        System.out.println("No Books Available");
                        break;
                    }
                    sc.nextLine();
                    System.out.print("Enter the Book name to search:");
                    String searchName = sc.nextLine();

                    boolean foundsearch = false;
                    for(Book b : books){
                        if(b.name.equalsIgnoreCase(searchName)){
                            foundsearch = true;
                            b.display();
                        }
                    }
                    if(!foundsearch){
                        System.out.println("Book Not Found ❌");
                        
                    }
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                
                default:
                    System.out.println("Invalid Choice");
            }
        }while(choice != 6);
        sc.close();


    }
}