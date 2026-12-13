package ru.netology.data;

import lombok.Value;

@Value
public class DeliveryData {
    String city;
    String date;
    String name;
    String phone;
}