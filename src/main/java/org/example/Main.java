package org.example;


import org.example.items.Book;
import org.example.items.DVD;
import org.example.items.Magazine;
import org.example.member.Student;
import org.example.member.Teacher;

import java.util.Scanner;


public class Main {

    Scanner in = new Scanner(System.in);
    Library library = new Library();
     void main() {


        int option;
        do {
            showMenu();
            System.out.print("Choose Option : ");
            option = in.nextInt();
            in.nextLine();

            switch (option){
                case 1 ->{
                    addItem();
                }
                case 2 ->{
                    registerMember();
                }
                case 3 ->{
                    displayItems();
                }
                case 4 ->{
                    displayMembers();
                }
                case 5 ->{
                    borrowItem();
                }
                case 6 ->{
                    returnItem();
                }
                case 0 ->{
                    option = 0;
                }
                default -> {
                    System.out.println("Invalid option");
                }
            }
        }while (option != 0);
    }

    private void returnItem() {
        System.out.print("Enter your member Id : ");
        int memberId = in.nextInt();
        if (memberId <= 0){
            System.out.println("invalid id");
            return;
        }
        System.out.print("Enter item Id : ");
        int itemId = in.nextInt();
        if (itemId <= 0){
            System.out.println("invalid id");
            return;
        }
        System.out.print("Enter days late : ");
        int daysLate = in.nextInt();
        if (daysLate < 0){
            System.out.println("invalid number");
            return;
        }
         library.returnItem(memberId,itemId,daysLate);
    }

    private void borrowItem() {
        System.out.print("Enter your member Id : ");
         int memberId = in.nextInt();
        if (memberId <= 0){
            System.out.println("invalid id");
            return;
        }
        System.out.print("Enter item Id : ");
        int itemId = in.nextInt();
        if (itemId <= 0){
            System.out.println("invalid id");
            return;
        }

         library.borrowItem(memberId,itemId);
    }

    private void displayMembers() {
         library.displayMembers();
    }

    private void displayItems() {
         library.displayItems();
    }

    private void registerMember() {
        int option;

        do {
            System.out.println("1. Teacher");
            System.out.println("2. Student");

            System.out.print("Choose Option : ");
            option = in.nextInt();
            in.nextLine();

            switch (option){
                case 1 -> {
                    System.out.print("Enter name: ");
                    String name = in.nextLine();
                    if (name.isBlank()){
                        System.out.println("invalid input");
                        break;
                    }
                    System.out.print("Enter department: ");
                    String department = in.nextLine();
                    if (department.isBlank()){
                        System.out.println("invalid input");
                        break;
                    }
                    library.registerMember(new Teacher(name,department));
                    option = 0;
                }
                case 2 -> {
                    System.out.print("Enter name: ");
                    String name = in.nextLine();
                    if (name.isBlank()){
                        System.out.println("invalid input");
                        break;
                    }
                    System.out.print("Enter grade: ");
                    int grade = in.nextInt();
                    in.nextLine();
                    if (grade < 0 || grade > 12){
                        System.out.println("invalid grade");
                        break;
                    }
                    library.registerMember(new Student(name,grade));
                    option = 0;
                }
                default -> {
                    System.out.println("invalid Option");
                }
            }
        }while (option != 0);
    }

    private void addItem() {
         int option;

         do {
             chooseItem();
             System.out.print("Choose Option : ");
             option = in.nextInt();
             in.nextLine();

             switch (option){
                case 1 -> {
                    System.out.print("Enter title: ");
                    String title = in.nextLine();
                    if (title.isBlank()){
                        System.out.println("invalid input");
                        break;
                    }
                    System.out.print("Enter author: ");
                    String author = in.nextLine();
                    if (author.isBlank()){
                        System.out.println("invalid input");
                        break;
                    }
                    library.addItem(new Book(title,author));
                    option = 0;
                }
                case 2 -> {
                    System.out.print("Enter title: ");
                    String title = in.nextLine();
                    if (title.isBlank()){
                        System.out.println("invalid input");
                        break;
                    }
                    System.out.print("Enter duration: ");
                    int duration = in.nextInt();
                    in.nextLine();
                    if (duration <= 0){
                        System.out.println("invalid input");
                        break;
                    }
                    library.addItem(new DVD(title,duration));
                    option = 0;
                }
                case 3 -> {
                    System.out.print("Enter title: ");
                    String title = in.nextLine();
                    if (title.isBlank()){
                        System.out.println("invalid input");
                        break;
                    }
                    System.out.print("Enter issue number: ");
                    int issueNumber = in.nextInt();
                    in.nextLine();
                    if (issueNumber <= 0){
                        System.out.println("invalid input");
                        break;
                    }
                    library.addItem(new Magazine(title,issueNumber));
                    option = 0;
                }
                default -> {
                    System.out.println("invalid Option");
                }
            }
        }while (option != 0);
    }

    private void chooseItem() {
        System.out.println("1. Book");
        System.out.println("2. DVD");
        System.out.println("3. Magazine");
    }

    private void showMenu() {
        System.out.println("1. Add item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
    }
}
