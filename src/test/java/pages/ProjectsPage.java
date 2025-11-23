package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;
import static io.qameta.allure.Allure.step;

public class ProjectsPage {

    public BoardsPage openBoardsPage(String name) {
        step("Открыть страницу доски", () -> {
            $x(String.format("//h6[text()='%s']", name)).sibling(0).click();
        });
        return new BoardsPage();
    }
}
