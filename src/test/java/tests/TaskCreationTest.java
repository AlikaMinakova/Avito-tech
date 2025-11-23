package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.CardsPage;

@Tag("create")
public class TaskCreationTest extends TestBase {
    CardsPage cardsPage = new CardsPage();

    @Test
    @DisplayName("Создание задачи с валидными данными")
    public void testCreateTask() {
        cardsPage.openPage()
                .clickButtonCreateTask()
                .InputName("New issue E2E")
                .InputDescription("создание тестовой задачи")
                .chooseProject("Редизайн карточки товара")
                .choosePriority("Medium")
                .chooseExecutor("Александра Ветрова")
                .clickCreateButton()
                .checkAppearTask("New issue E2E")
                .checkStatusTask("Backlog");
    }

    @Test
    @DisplayName("Создание задачи без обязательного поля 'Название'")
    public void testCreateTaskWithoutRequiredField() {
        cardsPage.openPage()
                .clickButtonCreateTask()
                .InputDescription("создание тестовой задачи")
                .chooseProject("Редизайн карточки товара")
                .choosePriority("Medium")
                .chooseExecutor("Александра Ветрова")
                .checkInactiveCreateButton();
    }

    @Test
    @DisplayName("Создание задачи со специфичным названием")
    public void testCreateTaskWithSpecificData() {
        cardsPage.openPage()
                .clickButtonCreateTask()
                .InputName("<script>alert('XSS')</script>")
                .InputDescription("создание тестовой задачи со специфичным названием")
                .chooseProject("Редизайн карточки товара")
                .choosePriority("Medium")
                .chooseExecutor("Александра Ветрова")
                .clickCreateButton()
                .checkAppearTask("<script>alert('XSS')</script>")
                .checkStatusTask("Backlog");
    }

}
