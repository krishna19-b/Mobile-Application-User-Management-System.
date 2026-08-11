package UserImplementation;

import User.User;

import java.util.*;
import java.util.function.Predicate;

public class UserRepository {
    ArrayList<User> users=  new ArrayList<User>();

    //Add User
    public void addUser(User user) {

        for(User u : users) {

            if(u.getId() == user.getId()) {
                System.out.println("User already exists");
                return;
            }
        }

        users.add(user);
        System.out.println("User added successfully");
    }

    //Display All
    public void displayAllUsers( ) {
        if(users.isEmpty()){
            System.out.println("Users is empty");
        }
        else{
            for(User u:users){
                System.out.println(u.getId()+" "+u.getName()+" "+u.getEmail()+" "+u.getAge());
            }
        }
    }
    // search User
    public Optional<User> getUser(int id) {
        for(User u:users){
            if(u.getId()==id){
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }

    // Update user
     public boolean updateUser(int id, String name, String email, int age) {
        for(User u:users) {
            if (u.getId() == id) {
                u.setName(name);
                u.setEmail(email);
                u.setAge(age);
                System.out.println("User updated successfully");
                return true;
            }
        }
        System.out.println("No such user");
        return false;
     }

     // Delete User

    public boolean deleteUser(int id){
         Iterator<User> itr=users.iterator();
         while(itr.hasNext()){
             User u=itr.next();
             if(u.getId()==id){
                 itr.remove();
                 System.out.println("User deleted successfully");
                 return true;
             }
         }
       return false;
    }

    // find User

    public Optional<User>  getUserById(int id){
        for(User u:users){
            if(u.getId()==id){
                System.out.println("User found successfully");
                return Optional.of(u);
            }
        }
        System.out.println("No such user");
        return Optional.empty();

    }


    //Sort User
    public ArrayList<User> sortUsers(){
        if(!users.isEmpty()){
            Collections.sort(users);
            return users;
        }
        return null;
    }

    // Filter
    public ArrayList<User> filerUsers(ArrayList<User> users1, Predicate<User> predicate){
        ArrayList<User> users2 = new ArrayList<User>();
        for(User u:users1){
            if(predicate.test(u)){
               users2.add(u);
            }
        }
          return users2;
    }

    // Paginate
    public ArrayList<User> paginateUser(int pageNumber,int pageSize,List<User> pUsers){
        ArrayList<User> users3=new ArrayList<User>();
           if(pageNumber<=0){
               System.out.println("Page number should be greater than 0");
               return null;
           }
           if(pageSize<=0){
               System.out.println("Page size should be greater than 0");
               return null;
           }
           int start=(pageNumber-1)*pageSize;
           int end=Math.min(start+pageSize,pUsers.size());
          return  new ArrayList<>(pUsers.subList(start,end));

    }
    public ArrayList<User> getAllUsers(){
        return  users;
    }


}
