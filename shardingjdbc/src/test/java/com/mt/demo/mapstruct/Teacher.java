package com.mt.demo.mapstruct;

import java.io.*;

/**
 * @Description TODO
 */
public class Teacher implements Cloneable, Serializable {
    private String name;
    private int age;
    private Student student;

    public Teacher(String name, int age){
        this.name = name;
        this.age = age;
    }
    // 覆盖
    @Override
    public Object clone() {
        Teacher t= null;
        try {
           t = (Teacher) super.clone();
           t.student = (Student) student.clone();
            return t;
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Object DeepCopy() throws Exception{
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(bos);
        oos.writeObject(this);

        ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());

        ObjectInputStream ois = new ObjectInputStream(bis);
        return  ois.readObject();
    }


}
