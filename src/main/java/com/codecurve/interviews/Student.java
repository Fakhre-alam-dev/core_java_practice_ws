package com.codecurve.interviews;



public class Student  {

    private Integer id;
    private String name;
    private volatile static Student student = null;


    private Student() {
    }

    public Student(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



    public static Student getInstance() {

        if(student==null){
            synchronized (Student.class){
                if(student==null){
                    student=new Student();
                }
            }
        }


        return student;
    }
}

