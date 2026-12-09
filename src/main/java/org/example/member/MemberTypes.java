package org.example.member;

public enum MemberTypes {
    STUDENT("Student"),
    TEACHER("Teacher");
    private String description;
    MemberTypes(String description){
        this.description = description;
    }
    String getDescription(){
        return description;
    }
}
