package ru.netology.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;
import ru.netology.data.DeliveryData;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class DeliveryPage {

    private final SelenideElement cityInput = $("[data-test-id='city'] input");
    private final SelenideElement dateInput = $("[data-test-id='date'] input");
    private final SelenideElement nameInput = $("[data-test-id='name'] input");
    private final SelenideElement phoneInput = $("[data-test-id='phone'] input");
    private final SelenideElement agreement = $("[data-test-id='agreement']");
    private final SelenideElement submitButton = $("button.button");
    private final SelenideElement replanButton = $(".button__content");
    private final SelenideElement notification = $(".notification__content");
    private final SelenideElement successNotification =
            $("[data-test-id='success-notification'] .notification__content");

    public void openPage() {
        open("http://localhost:9999");
    }

    public void fillForm(DeliveryData data) {
        cityInput.setValue(data.getCity());
        setDate(data.getDate());
        nameInput.setValue(data.getName());
        phoneInput.setValue(data.getPhone());
        agreement.click();
    }

    // Поле даты предзаполнено: выделяем, удаляем, вводим заново
    public void setDate(String date) {
        dateInput.doubleClick().sendKeys(Keys.DELETE);
        dateInput.setValue(date);
    }

    public void submit() {
        submitButton.click();
    }

    public void replan() {
        replanButton.shouldBe(visible, Duration.ofSeconds(15)).click();
    }

    public void verifyPlanned(String date) {
        notification.shouldBe(visible, Duration.ofSeconds(15))
                .shouldHave(text("Встреча успешно запланирована на " + date));
    }

    public void verifyReplanned(String date) {
        successNotification.shouldBe(visible, Duration.ofSeconds(15))
                .shouldHave(text(date));
    }
}