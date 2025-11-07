package com.JIngyao.Innerclass;

public class Outer {

    public int num01;
    public static int num02;
    //成员内部类
    public class Inner01 {
        public void show(){
            System.out.println("show01");
            System.out.println(num01);
            System.out.println(num02);
        }
    }
    //静态内部类
    public static class Inner02 {
        public static int num03;
        public void show(){
            System.out.println("show02");
            System.out.println(num03);
            System.out.println(Outer.num02);
            //System.out.println(Outer.num01);//报错
        }
    }

}
