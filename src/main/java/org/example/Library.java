package org.example;

import org.example.items.LibraryItem;
import org.example.member.Member;

public class Library {
    private LibraryItem [] items;
    private Member [] members;

    private int countOfItem;
    private int countOfMember;

    Library(){
        items = new LibraryItem[10];
        members = new Member[10];
        countOfItem = 0;
        countOfMember = 0;
    }

    public boolean addItem(LibraryItem item){
        if (this.items.length <= countOfItem ){
            System.out.println("Out of Boundaries");
            return false;
        }else {
            this.items[countOfItem]  = item;
            countOfItem++;
            return true;
        }
    }

    public boolean registerMember(Member member){
        if (this.members.length <= countOfMember ){
            System.out.println("Out of Boundaries");
            return false;
        }else {
            this.members[countOfMember]  = member;
            countOfMember++;
            return true;
        }
    }

    public LibraryItem findItem(int id){
        for (LibraryItem item : items){
            if (item.getId() == id){
                return item;
            }
        }
        return null;
    }

    public Member findMember(int id){
        for (Member member : members){
            if (member.getMembershipId() == id){
                return member;
            }
        }
        return null;
    }

    public boolean borrowItem(int memberId,int itemId){
        LibraryItem item = findItem(itemId);
        Member member = findMember(memberId);
        if (member == null){
            System.out.println("invalid id");
            return false;
        }
        if (item == null){
            System.out.println("invalid id");
            return false;
        }
        if (member.canBorrow() && item.isAvailable()){
            item.borrowBy(memberId);
            member.addBorrowed();
            return true;
        }else if (!member.canBorrow()){
            System.out.println("Out of Boundaries");
            return false;
        }else {
            System.out.println("Out of Boundaries");
            return false;
        }
    }

    public double returnItem(int memberId,int itemId,int daysLate){
        LibraryItem item = findItem(itemId);
        Member member = findMember(memberId);
        if (member == null){
            System.out.println("invalid id");
            return -1;
        }
        if (item == null){
            System.out.println("invalid id");
            return -1;
        }
        if (daysLate < 0){
            System.out.println("invalid number");
            return -1;
        }
        if (item.getMemberId() != memberId){
            System.out.println("invalid operation");
            return -1;
        }

        item.returnBy(memberId);
        member.removeBorrowed();
        return item.calculateLateFee(daysLate);
    }

    public void displayItems(){
        if (countOfItem == 0) {
            System.out.println("No items available");
            return;
        } else {
            for (LibraryItem item : items) {
                if (item == null){
                    return;
                }
                System.out.println(item.getSummary());
            }
        }
    }

    public void displayMembers(){
        if (countOfMember == 0) {
            System.out.println("No members available");
            return;
        } else {
            for (Member member : members) {
                if (member == null){
                    return;
                }
                System.out.println(member.getSummary());
            }
        }
    }
}
