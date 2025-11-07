package com.Jingyao.singleinstance;
//单例类
public class A {
    //定义一个静态变量，用于本类唯一对象
    private static A a = new A();
    //私有构造器，保证单例
    private A(){

    }

    public static A getInstance(){
        return a;
    }

}
