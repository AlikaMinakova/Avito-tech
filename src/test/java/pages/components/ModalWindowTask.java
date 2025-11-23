package pages.components;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import pages.CardsPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static io.qameta.allure.Allure.step;

public class ModalWindowTask {

    ElementsCollection inputFields = $$x("//div[@role='presentation']//input"),
            dropDownList = $$x("//div[@role='presentation']//label[@id='select-label']/..");
    SelenideElement inputDescription = $x("//div[@role='presentation']//textarea"),
            createButton = $x("//div[@role='presentation']//button"),
            modalWindow = $x("//div[@role='presentation']");


    public ModalWindowTask InputName(String name) {
        step("Ввести поле Название", () -> {
            inputFields.get(0).setValue(name);
        });
        return this;
    }

    public ModalWindowTask InputDescription(String description) {
        step("Ввести поле Описание", () -> {
            inputDescription.setValue(description);
        });
        return this;
    }

    public ModalWindowTask chooseProject(String project) {
        step("Выбрать проект", () -> {
            dropDownList.get(0).click();
            $x(String.format("//li[text()='%s']", project)).click();
        });
        return this;
    }

    public ModalWindowTask choosePriority(String priority) {
        step("Выбрать приоритет", () -> {
            dropDownList.get(1).click();
            $x(String.format("//li[text()='%s']", priority)).click();
        });
        return this;
    }

    public ModalWindowTask chooseExecutor(String executor) {
        step("Выбрать исполнителя", () -> {
            dropDownList.get(3).click();
            $x(String.format("//li[text()='%s']", executor)).click();
        });
        return this;
    }

    public CardsPage clickCreateButton() {
        step("Нажать кнопку создать", () -> {
            createButton.click();
        });
        return new CardsPage();
    }

    public CardsPage checkInactiveCreateButton() {
        step("Проверить, что кнопка создать неактивна", () -> {
            createButton.shouldBe(disabled);
        });
        return new CardsPage();
    }

    public ModalWindowTask checkAppearWindow() {
        step("Проверить появление окна задачи", () -> {
            modalWindow.shouldBe(appear);
        });
        return this;
    }

    public ModalWindowTask checkFieldName(String name) {
        step("Проверить, что название соответствует задаче", () -> {
            inputFields.get(0).shouldHave(value(name));
        });
        return this;
    }

    public ModalWindowTask checkFieldDescription(String description) {
        step("Проверить, что описание соответствует задаче", () -> {
            inputDescription.shouldHave(text(description));
        });
        return this;
    }

    public ModalWindowTask checkFieldProject(String project) {
        step("Проверить, что проект соответствует задаче", () -> {
            inputFields.get(1).$x("./../div").shouldHave(text(project));
        });
        return this;
    }

    public ModalWindowTask checkFieldPriority(String priority) {
        step("Проверить, что приоритет соответствует задаче", () -> {
            inputFields.get(2).$x("./../div").shouldHave(text(priority));
        });
        return this;
    }

    public ModalWindowTask checkFieldStatus(String status) {
        step("Проверить, что статус соответствует задаче", () -> {
            inputFields.get(3).$x("./../div").shouldHave(text(status));
        });
        return this;
    }

    public ModalWindowTask checkFieldExecutor(String executor) {
        step("Проверить, что исполнитель соответствует задаче", () -> {
            inputFields.get(4).$x("./../div").shouldHave(text(executor));
        });
        return this;
    }
}
