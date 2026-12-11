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
            option = readInt();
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
                default -> {
                    System.out.println("Invalid option");
                }
            }
        }while (option != 0);
    }

    private void returnItem() {
        System.out.print("Enter your member Id : ");
        int memberId = readInt();
        if (memberId <= 0){
            System.out.println("invalid id");
            return;
        }
        System.out.print("Enter item Id : ");
        int itemId = readInt();
        if (itemId <= 0){
            System.out.println("invalid id");
            return;
        }
        System.out.print("Enter days late : ");
        int daysLate = readInt();
        if (daysLate < 0){
            System.out.println("invalid number");
            return;
        }
         double fee =library.returnItem(memberId,itemId,daysLate);
        if (fee != -1){
            System.out.println("late fee: " + fee);
        }
    }

    private void borrowItem() {
        System.out.print("Enter your member Id : ");
         int memberId = readInt();
        if (memberId <= 0){
            System.out.println("invalid id");
            return;
        }
        System.out.print("Enter item Id : ");
        int itemId = readInt();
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
            option = readInt();

            switch (option){
                case 1 -> {
                    System.out.print("Enter Id");
                    int id = readInt();
                    if (id <=0){
                        System.out.println("invalid Id");
                        break;
                    }
                    if (library.isMemberIdExists(id)){
                        System.out.println("ID is exist");
                        break;
                    }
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

                    library.registerMember(new Teacher(name,id,department));
                    option = 0;
                }
                case 2 -> {
                    System.out.print("Enter Id");
                    int id = readInt();
                    if (id <=0){
                        System.out.println("invalid Id");
                        break;
                    }
                    if (library.isMemberIdExists(id)){
                        System.out.println("ID is exist");
                        break;
                    }
                    System.out.print("Enter name: ");
                    String name = in.nextLine();
                    if (name.isBlank()){
                        System.out.println("invalid input");
                        break;
                    }
                    System.out.print("Enter grade: ");
                    int grade = readInt();
                    if (grade <= 0 || grade > 12){
                        System.out.println("invalid grade");
                        break;
                    }
                    library.registerMember(new Student(name,id,grade));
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
             option = readInt();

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
                    int duration = readInt();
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
                    int issueNumber = readInt();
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
    private int readInt() {
        while (true) {
            String input = in.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
