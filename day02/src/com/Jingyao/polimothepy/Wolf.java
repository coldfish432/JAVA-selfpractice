package com.Jingyao.polimothepy;

public class Wolf extends Animal{

    public Wolf() {
        super("Wolf");
    }

    @Override
    void run(){
        System.out.println("run fast");
    }

    void Eatsheep(){
        System.out.println("Eatsheep");
    }
}
