package com.JIngyao.Lambda;
//lambda基本作用：替代一些匿名内部类
public class Test {
    public static void main(String[] args) {
    //不能简化不是接口的匿名内部类
        Animal animal =new Animal(){
            public void voice(){
                System.out.println("LOL");
            }
        };
        animal.voice();

    //简化函数式接口的匿名内部类
        People people02 = () -> System.out.println("swim");
        people02.swim();
    }
}


abstract class Animal {
    public void voice() {}
}
//函数式接口：只有一个抽象方法的接口
@FunctionalInterface//可以用来声明函数式接口
interface People{
    void swim();
}


