package org.example.items;

abstract public class LibraryItem {
    private final int id;
    private String title;
    private int memberId;

    private ItemsType type;

    private static int countItems = 0;

    LibraryItem(String title, ItemsType type) {
        id = countItems + 1;
        if(title.isBlank()){
            throw new IllegalArgumentException("");
        }
        this.title = title;
        this.type = type;

        countItems++;
    }

    public int getId() {
        return id;
    }

    public int getMemberId() {
        return memberId;
    }

    public boolean isAvailable() {
        return memberId == 0;
    }

    public boolean borrowBy(int memberId) {
        if (memberId <= 0){
            System.out.println("invalid id");
            return false;
        }
        if (this.memberId == 0) {
            this.memberId = memberId;
            return true;
        } else {
            System.out.println("item not available");
            return false;
        }
    }

    public boolean returnBy(int memberId) {
        if (this.memberId == memberId) {
            this.memberId = 0;
            return true;
        } else {
            return false;
        }
    }

    abstract public double calculateLateFee(int daysLate);

    public String getSummary(){
        return type.getDescription() + " ID: " + id + " Title: " + title + " " + getExtraDetail() + " Is Available: " + isAvailable() + " borrower Id: " + memberId;
    }

    public String getTitle() {
        return title;
    }

    public ItemsType getType() {
        return type;
    }

    public static int getCountItems() {
        return countItems;
    }

    abstract public String getExtraDetail();

}

