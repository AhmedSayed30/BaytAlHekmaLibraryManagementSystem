package org.example.member;

public class Teacher  extends Member{
    private String department;
    public Teacher(String name, int id,String department) {
        super(name, id,5, MemberTypes.TEACHER);
        this.department = department;
    }

    @Override
    public String getExtraDetail() {
        return "department: " + department;
    }
}
