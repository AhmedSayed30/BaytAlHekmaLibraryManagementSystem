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
            System.out.println(this.items[countOfItem].getSummary());
            countOfItem++;
            return true;
        }
    }

    public boolean isMemberIdExists(int id){
        for (Member member : members){
            if(member == null){
                return false;
            }else if(member.getMembershipId() == id){
                return true;
            }
        }
        return false;
    }

    public boolean registerMember(Member member){
        if (this.members.length <= countOfMember ){
            System.out.println("Out of Boundaries");
            return false;
        }else {
            this.members[countOfMember]  = member;
            System.out.println(this.members[countOfMember].getSummary());
            countOfMember++;
            return true;
        }
    }

    public LibraryItem findItem(int id){
        for (LibraryItem item : items){
            if (item == null){
                return null;
            }
            if (item.getId() == id){
                return item;
            }
        }
        return null;
    }

    public Member findMember(int id){
        for (Member member : members){
            if (member == null){
                return null;
            }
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
            boolean state = item.borrowBy(memberId);
            if (state) {
                member.addBorrowed();
                System.out.println("success operation");
                return true;
            }else {
                System.out.println("fail operation");
                return false;
            }
        }else if (!member.canBorrow()){
            System.out.println("Out of Limit");
            return false;
        }else {
            System.out.println("item not available");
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

        boolean state = item.returnBy(memberId);
        if (state) {
            member.removeBorrowed();
            return item.calculateLateFee(daysLate);
        }else {
            return -1;
        }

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
