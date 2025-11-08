package com.HibernateDemo;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

@Entity
@Table(name="student_details") // optional way to change table name and "not entity name".
public class Student {
    @Id // making sid as primary key
    private int sId;
    private String sName;
    // @Transient annotation: column are not stored in DB but can be used for computation and calculations
    private int age;

    // setters
    public void setsId(int sId) {
        this.sId = sId;
    }

    public void setsName(String sName) {
        this.sName = sName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    //getters
    public int getsId() {
        return sId;
    }
    public String getsName() {
        return sName;
    }
    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "sId=" + sId +
                ", sName=" + sName +
                ", age=" + age +
                '}';
    }

}
