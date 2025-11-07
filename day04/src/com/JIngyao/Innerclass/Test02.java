package com.JIngyao.Innerclass;

public class Test02 {

    public static void main(String[] args) {
        //匿名内部类
        Swim student = new Swim() {
            @Override
            public void swimming() {
                System.out.println("Student swimming");
            }
        };
        start(student);

        //另一种写法
        start(new Swim() {
            @Override
            public void swimming() {
                System.out.println("Teacher swimming");
            }
        });

        Student student01 = new Student();
        student01.swimming();
    }

    public static void start(Swim swim){
        System.out.println("START");
        swim.swimming();
        System.out.println("END");
    }

    interface Swim{
        void swimming();
    }

    static class Student implements Swim{
        public void swimming(){
            System.out.println("Student swim");
        }
    }

    static class Teacher implements Swim{
        public void swimming(){
            System.out.println("Teacher swimming");
        }
    }
}
