package org.example.items;

public enum ItemsType {
    BOOK("Book"),
    MAGAZINE("Magazine"),
    DVD("DvD");
    private String description;
    ItemsType(String description){
        this.description = description;
    }
    String getDescription(){
        return description;
    }
}
