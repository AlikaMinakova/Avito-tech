package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import pages.components.ModalWindowTask;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.CollectionCondition.texts;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static io.qameta.allure.Allure.step;

public class CardsPage {
    private final String TITLE_TEXT = "Список задач";

    SelenideElement buttonCreateTask = $x("//header//button"),
            modalWindowTitle = $x("//div[@role='presentation']//h5"),
            listTasks = $x("//div[contains(@class,'MuiStack-root')]"),
            searchField = $x("//input[@placeholder='Поиск']"),
            boards = $x("//a[@href='/boards']"),
            statusFilter = $x("//label[text()='Статус']/.."),
            boardFilter = $x("//label[text()='Доска']/..");

    public CardsPage openPage() {
        step("Открыть страницу", () -> {
            open("/");
            $x("//h4").shouldHave(text(TITLE_TEXT));
        });
        return this;
    }

    public ElementsCollection nameOnTask() {
        return $$x("//h6");
    }

    public ElementsCollection statusOnTask() {
        return $$x("//span[contains(@class,'MuiChip-label')]");
    }

    public ElementsCollection boardOnTask() {
        return $$x("//p");
    }

    public ModalWindowTask clickButtonCreateTask() {
        step("Нажать кнопку СОЗДАТЬ ЗАДАЧУ", () -> {
            buttonCreateTask.click();
            modalWindowTitle.shouldBe(visible);
        });
        return new ModalWindowTask();
    }

    public CardsPage checkAppearTask(String title) {
        step("проверяем, что задача создана", () -> {
            listTasks.lastChild().$x(".//h6").shouldHave(text(title));
        });
        return this;
    }

    public CardsPage checkStatusTask(String status) {
        step("проверяем, что статус задачи Backlog", () -> {
            listTasks.lastChild().$x(".//span").shouldHave(text(status));
        });
        return this;
    }

    public ModalWindowTask openTask(String title) {
        step("Открыть задачу", () -> {
            $x(String.format("//h6[text()='%s']", title)).scrollTo().click();
        });
        return new ModalWindowTask();
    }

    public CardsPage searchTask(String search) {
        step("Искать задачу по названию", () -> {
            searchField.setValue(search).pressEnter();

        });
        return this;
    }

    public CardsPage searchByStatus(String status) {
        step("Искать задачу по статусу", () -> {
            statusFilter.click();
            $x(String.format("//li[contains(@class, 'MuiButtonBase-root') and text()='%s']", status)).click();

        });
        return this;
    }

    public CardsPage searchByBoard(String board) {
        step("Искать задачу по доске", () -> {
            boardFilter.click();
            $x(String.format("//li[contains(@class, 'MuiButtonBase-root') and text()='%s']", board)).click();

        });
        return this;
    }


    public CardsPage checkSearchByName(String name) {
        step("Проверить поиск по названию задачи", () -> {
            nameOnTask().shouldHave(sizeGreaterThan(0));
            for (SelenideElement result : nameOnTask()) {
                result.shouldHave(matchText(String.format("(?i).*%s.*", name)));
            }

        });
        return this;
    }

    public CardsPage checkSearchByStatus(String status) {
        step("открываем таск", () -> {
            statusOnTask().shouldHave(sizeGreaterThan(0));
            for (SelenideElement result : statusOnTask()) {
                result.shouldHave(text(status));
            }

        });
        return this;
    }

    public CardsPage checkSearchByBoard(String board) {
        step("открываем таск", () -> {
            boardOnTask().shouldHave(sizeGreaterThan(0));
            for (SelenideElement result : boardOnTask()) {
                result.shouldHave(text(board));
            }

        });
        return this;
    }

    public ProjectsPage openProjects() {
        step("открываем таск", () -> {
            boards.click();
        });
        return new ProjectsPage();
    }

}
