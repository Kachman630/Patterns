package ru.netology;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.data.DataGenerator;
import ru.netology.data.DeliveryData;
import ru.netology.pages.DeliveryPage;

public class ReplanDeliveryTest {

    private DeliveryPage deliveryPage;

    @BeforeEach
    void setUp() {
        deliveryPage = new DeliveryPage();
        deliveryPage.openPage();
    }

    @Test
    void shouldReplanDeliveryWithNewDate() {
        DeliveryData data = DataGenerator.generateDeliveryData();
        String newDate = DataGenerator.generateDate(10);

        // 1. Первая заявка
        deliveryPage.fillForm(data);
        deliveryPage.submit();
        deliveryPage.verifyPlanned(data.getDate());

        // 2. Меняем ТОЛЬКО дату и отправляем повторно
        deliveryPage.setDate(newDate);
        deliveryPage.submit();

        // 3. Система предлагает перепланировать — соглашаемся
        deliveryPage.replan();

        // 4. Встреча перенесена на новую дату
        deliveryPage.verifyReplanned(newDate);
    }
}
