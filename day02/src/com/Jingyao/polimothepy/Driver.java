package com.Jingyao.polimothepy;

public class Driver {
    public static void main(String[] args) {

        Animal a = new tortoise();
        Animal b = new Wolf();

        a.run();
        b.run();

        //强制转换
        Wolf w2 = (Wolf) b;
        w2.Eatsheep();
        w2.run();
        //类型错误编译期不会报错，运行后保报错
        Wolf w3 = (Wolf) a;

        Wolf w1 = new Wolf();
        w1.Eatsheep();

    }

    public static void go(Animal a){
        a.run();
        //强制转换前建议用instanceof检测强转类型
        if(a instanceof Wolf){
            Wolf w = (Wolf)a;
            w.Eatsheep();
        }else {
            tortoise t= (tortoise)a;
            t.Shrinkhead();
        }
    }
}
