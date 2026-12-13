package ru.netology.data;

import com.github.javafaker.Faker;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class DataGenerator {

    private DataGenerator() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    private static final Faker faker = new Faker(new Locale("ru"));
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public static String generateDate(int daysToAdd) {
        return LocalDate.now().plusDays(daysToAdd).format(formatter);
    }

    public static String generateCity() {
        String[] validCities = {"Москва", "Санкт-Петербург", "Новосибирск", "Екатеринбург",
                "Казань", "Нижний Новгород", "Самара", "Ростов-на-Дону"};
        return validCities[faker.number().numberBetween(0, validCities.length)];
    }

    public static String generateName() {
        return faker.name().firstName() + " " + faker.name().lastName();
    }

    public static String generatePhone() {
        return "+7" + faker.number().digits(10);
    }

    public static DeliveryData generateDeliveryData() {
        return new DeliveryData(
                generateCity(),
                generateDate(3),  // через 3 дня от текущей даты
                generateName(),
                generatePhone()
        );
    }
}