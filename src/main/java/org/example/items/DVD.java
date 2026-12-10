package org.example.items;

public class DVD extends LibraryItem{
    private int duration;

    public DVD(String title, int duration){
        super(title, ItemsType.DVD);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public double calculateLateFee(int daysLate){
        return daysLate * 1;
    }

    @Override
    public String getExtraDetail() {
        return "Duration: " + duration + " minutes.";
    }
}
