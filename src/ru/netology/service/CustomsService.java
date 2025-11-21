package ru.netology.service;

public class CustomsService {
    public static final int VALUE_RATE = 100;

    public static int calcTariff(int price, int weight) {

        int total = weight*VALUE_RATE + price/100;

        return total;
    }
}
