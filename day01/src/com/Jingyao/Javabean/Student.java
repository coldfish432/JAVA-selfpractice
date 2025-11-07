package com.Jingyao.Javabean;

public class Student {

    private String name;
    private double chinese;
    private double math;

    public String getName(){
        return name;
    }

    public void setName(String name){}

    public double getChinese() {
        return chinese;
    }

    public void setChinese(int chinese) {
        this.chinese = chinese;
    }

    public double getMath() {
        return math;
    }

    public void setMath(int math) {
        this.math = math;
    }



    public Student(String name,double chinese,double math){
        this.name = name;
        this.chinese = chinese;
        this.math = math;
    }
}
