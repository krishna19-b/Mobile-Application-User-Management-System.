import User.User;
import UserImplementation.UserRepository;

import java.util.ArrayList;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc=new java.util.Scanner(System.in);
        UserRepository userRep=new UserRepository();
        int choice;
        do {
            System.out.println("----------Welcome to Mobile Application User Management System----------");
            System.out.println("1. Add User");
            System.out.println("2. Update User");
            System.out.println("3. Delete User");
            System.out.println("4. Display Users");
            System.out.println("5. Find User");
            System.out.println("6.Sort Users");
            System.out.println("7.Filter Users");
            System.out.println("8. Paginate");
            System.out.println("9. Exit");
            System.out.println("Enter your choice");
             choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter User Id:");
                    int id = sc.nextInt();
                    System.out.println("Enter User Name:");
                    String name = sc.next();
                    System.out.println("Enter User Email:");
                    String email = sc.next();
                    System.out.println("Enter User Age:");
                    int age = sc.nextInt();
                    userRep.addUser(new User(id, name, email, age));
                    break;

                case 2:
                    System.out.println("Updated User:");
                    System.out.println("Enter User id");
                    int id1 = sc.nextInt();
                    System.out.println("Enter User Name:");
                    String name1 = sc.next();
                    System.out.println("Enter User Email:");
                    String email1 = sc.next();
                    System.out.println("Enter User Age:");
                    int age1 = sc.nextInt();
                    userRep.updateUser(id1, name1, email1, age1);
                    break;

                case 3:
                    System.out.println("Deleted User:");
                    System.out.println("Enter User id");
                    int id2 = sc.nextInt();
                    userRep.deleteUser(id2);
                    break;

                case 4:
                    System.out.println("Display Users");
                    userRep.displayAllUsers();
                    break;

                case 5:
                    System.out.println("Find User");
                    int id3 = sc.nextInt();
                    Optional<User> optional = userRep.getUserById(id3);
                    if (optional.isPresent()) {
                        System.out.println(optional.get());
                    } else {
                        System.out.println("User not found");
                    }
                    break;


                case 6:
                    System.out.println("Sort Users");
                    ArrayList<User> list = userRep.sortUsers();
                    if (!list.isEmpty()) {
                        for (User u1 : list) {
                            System.out.println(u1);
                        }
                    }
                    break;

                case 7:
                    System.out.println("Filter Users");
                    ArrayList<User> list3 = userRep.filerUsers(userRep.getAllUsers(), u2 -> {
                        return u2.getAge() > 18;
                    });
                    for (User u2 : list3) {
                        System.out.println(u2);
                    }
                    break;
                case 8:
                    System.out.println("Paginate Users");
                    System.out.println("Enter page Number");
                    int pageNumber = sc.nextInt();
                    System.out.println("Enter page Size");
                    int pageSize = sc.nextInt();
                    ArrayList<User> list4 = userRep.paginateUser(pageNumber, pageSize, userRep.getAllUsers());
                    for (User u3 : list4) {
                        System.out.println(u3);
                    }
                    break;
                case 9:
                    System.out.println("Exit");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }while(choice!=9);
    }
}
