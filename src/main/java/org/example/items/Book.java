package org.example.items;

public class Book extends LibraryItem{
    private String author;

    public Book(String title, String author){
        super(title, ItemsType.BOOK);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public double calculateLateFee(int daysLate){
        return daysLate * .50;
    }

    @Override
    public String getExtraDetail() {
        return "Author: " + author;
    }
}
