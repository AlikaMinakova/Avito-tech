package pages;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;
import static io.qameta.allure.Allure.step;

public class BoardsPage {
    public BoardsPage checkBoard(String title) {
        step("Проверить название доски", () -> {
            $x("//h4").shouldHave(text(title));
        });
        return this;
    }
}
