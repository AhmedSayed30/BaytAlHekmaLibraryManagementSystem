package org.example.items;

public class Magazine extends LibraryItem{
    private int issueNumber;

    public Magazine(String title, int issueNumber){
        super(title, ItemsType.MAGAZINE);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public double calculateLateFee(int daysLate){
        return daysLate * .25;
    }

    @Override
    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }
}
