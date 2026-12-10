package org.example.member;

public abstract class Member {
    private final int membershipId;
    private String name;
    private int borrowingLimit;
    private int numOfItemsHeld;
    private MemberTypes types;

    static private int countOfMember = 0;

    Member(String name, int borrowingLimit, MemberTypes types){
        if(name.isBlank()){
            throw new IllegalArgumentException("");
        }
        this.name = name;
        this.borrowingLimit = borrowingLimit;
        this.types = types;
        numOfItemsHeld = 0;

        membershipId = countOfMember + 1;
        countOfMember++;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public boolean canBorrow(){
        return borrowingLimit > numOfItemsHeld;
    }

    public void addBorrowed(){
        if (canBorrow()) {
            numOfItemsHeld++;
        }
    }

    public void removeBorrowed(){
        if (numOfItemsHeld != 0){
            numOfItemsHeld--;
        }
    }

    public String getExtraDetail(){
        return "";
    }

    public String getSummary(){
        return types.getDescription() + " Name: " + name + " Id: " + membershipId + " " +
                getExtraDetail() + " Held count: " +numOfItemsHeld + " limit: " + borrowingLimit;
    }
}
