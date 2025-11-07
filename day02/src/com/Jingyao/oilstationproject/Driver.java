package com.Jingyao.oilstationproject;

import java.util.Scanner;

public class Driver {

    public static void main(String[] args) {

        GoldCard goldCard = new GoldCard("A56B3", "Zhang", "300 567 4990", 100000);
        SilverCard silverCard = new SilverCard("B70E1", "Wang", "769 431 1094", 3000);

        pay(goldCard);
        pay(silverCard);

    }

    public static void pay(Client client) {
        System.out.println("输入消费金额");
        Scanner sc = new Scanner(System.in);
        double money = sc.nextDouble();
        client.consume(money);
    }
}
