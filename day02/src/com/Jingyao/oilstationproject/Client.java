package com.Jingyao.oilstationproject;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
//getter&setter
@Data
//无参构造器
@NoArgsConstructor
//有参构造器
@AllArgsConstructor

public class Client {
    private String car_number;
    private String client_name;
    private String phone_number;
    private double money;

    public void deposit(double money){
        this.money += money;
    }

    public void consume(double money){
        this.money -= money;
    }

}
