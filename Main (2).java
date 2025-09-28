//add user name who comment

import java.util.Scanner;
import java.util.ArrayList;


class Account{
    ArrayList<String> username = new ArrayList<>();
    ArrayList<String> password = new ArrayList<>();
}

class userposts extends Account{
    ArrayList<String> post = new ArrayList<>();
    ArrayList<Integer> like = new ArrayList<>();
    ArrayList<String> comment = new ArrayList<>();
}


class form extends userposts{
    String user, pass, pst, comt;
    int index, choice, action, posts;
    
    public void register(){
        Scanner input = new Scanner(System.in);
        System.out.println();
        System.out.println("== Register ==");
        System.out.print("Username: ");
        user = input.nextLine();
        
        if(username.contains(user)){
            System.out.println("Username already exists");
            return;
        }
        
        System.out.print("Password: ");
        pass = input.nextLine();
        
        username.add(user);
        password.add(pass);
        System.out.println();
        System.out.println("Succesfully Registerd");
    }
    
    public void login(){
        Scanner input = new Scanner(System.in);
        System.out.println();
        System.out.println("== Log-in ==");
        System.out.print("Username: ");
        user = input.nextLine();
        
        System.out.print("Password: ");
        pass = input.nextLine();
        
        boolean valid = false;
        
        for(int i = 0; i < username.size(); i++){
            if(username.get(i).equals(user) && password.get(i).equals(pass)){
                index = i;
                valid = true;
                break;
            }
        }
        if(valid){
            System.out.println();
            System.out.println("Login Succesfully");
            
        while(true){
            System.out.println();
            System.out.println("Welcome " + user);
            for(int i = 0; i < post.size(); i++){
                System.out.println( (i + 1)+"." +"=== Post ===");
                System.out.println("Username: "+ username.get(index));
                System.out.println("Post: "+ post.get(i));
                System.out.println("like: "+ (like.size() > i ? like.get(i): 0 ));
                System.out.println("comment: "+ (comment.size() > i ? comment.get(i): " No comments yet"));
                System.out.println();
            }
            
            System.out.println("1. Post");
            System.out.println("2. Choose post");
            System.out.println("3. Log-out");
            choice = input.nextInt();
            input.nextLine();
            
        
        if(choice == 1){
            System.out.println();
            System.out.print("Whats on your mind? ");
            pst = input.nextLine();
            post.add(pst);
        } 
        
        else if(choice == 2){
                    System.out.println();
                   System.out.println("Choose a post");
                   posts = input.nextInt();
                   input.nextLine();
            if(posts > 0 && posts <= post.size()){
                System.out.println("1.Add Like");
                System.out.println("2.Add Comment");
                action = input.nextInt();
                input.nextLine();
                
                if(action == 1){
                    if(posts-1 < like.size()){
                        like.set(posts-1, like.get(posts-1)+ 1);
                    } else{
                        like.add(1);
                    }
                    System.out.println("You add a like");
                } else{
                    System.out.println();
                    System.out.print("Add your comment: ");
                    comt = input.nextLine();
                    comment.add(comt);
                    
                    if(posts-1 < comment.size()){
                        comment.set(posts-1, comment.get(posts-1));
                    } else {
                        comment.add(comt);
                    }
                }
             } else {
                System.out.println("returning..");
             }
            }
          
            else{
                System.out.println();
                System.out.println("Logged out");
                break;
            }
        }
            
        }
        else{
            System.out.println("Incorrect Credentials");
        }
    }
}

public class Main{
    public static void main(String[] args){
        
        int choice;
        form aprs = new form();
        Scanner input = new Scanner(System.in);
        
        while(true){
        System.out.println("Welcome to Java Facebook");
        System.out.println("1. Register");
        System.out.println("2. Log-in");
        System.out.println("3. Exit");
        choice = input.nextInt();
        input.nextLine();
        
        
                 if(choice == 1){
                aprs.register();
            }
                else if(choice == 2){
                        aprs.login();
                } 
                else{
                    System.out.println("Thankyou for using Java Facebook");
                    break;
                }
            
        }
    }
}


