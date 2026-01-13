package test15_16_17_18_19클래스.Test15_클래스;

public class Student {
    String name;
    int age;
    String add;
    String studentNumber;
    String phoneNumber;

    public Student(String name, int age, String add, String studentNumber, String phoneNumber) {
        this.name = name;
        this.age = age;
        this.add = add;
        this.studentNumber = studentNumber;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getAdd() {
        return add;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setAdd(String add) {
        this.add = add;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", add='" + add + '\'' +
                ", studentNumber='" + studentNumber + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
