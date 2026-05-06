package model;

public class Student {

    private int grNo;
    private String name;
    private String className;
    private String fatherName;

    // constructor
    public Student(int grNo, String name, String className, String fatherName) {
        this.grNo = grNo;
        this.name = name;
        this.className = className;
        this.fatherName = fatherName;
    }

    // getters
    public int getGrNo() {
        return grNo;
    }

    public String getName() {
        return name;
    }

    public String getClassName() {
        return className;
    }

    public String getFatherName() {
        return fatherName;
    }

    // setters
    public void setGrNo(int grNo) {
        this.grNo = grNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }
}