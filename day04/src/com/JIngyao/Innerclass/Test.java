package com.JIngyao.Innerclass;

public class Test {
    public static void main(String[] args) {
        //创建对象方法
        Outer.Inner01 a = new Outer().new Inner01();
        Outer.Inner02 b = new Outer.Inner02();

        a.show();
        b.show();

        Animal animal01 = new Animal();
        animal01.voice();

        //匿名内部类(不需要声明名字，有一个默认名字）,本质是子类，立刻创建一个自立对象
        Animal animal02 = new Animal() {
            @Override
            public void voice() {
                System.out.println("LOL");
            }
        };

        animal02.voice();
    }
}
