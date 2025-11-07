package com.Jingyao.oilstationproject;

public class GoldCard extends Client{


    public GoldCard(String car_number, String client_name, String phone_number, double saved_money) {
        super(car_number, client_name, phone_number, saved_money);
    }

    @Override
    public void consume(double money) {
        if(money >= getMoney()){
            System.out.println("余额不足");
        }else{
            System.out.println("当前余额为" + (getMoney() - 0.8 * money));
        }

        if(money >= 200){
            PrintWashTicket();
        }
    }

    public void PrintWashTicket(){
        System.out.println("Wash Ticket");
    }

}
