package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.CardsPage;

@Tag("view")
public class TaskViewTest extends TestBase {
    CardsPage cardsPage = new CardsPage();

    @Test
    @DisplayName("Открытие карточки задачи")
    public void testOpenTask() {
        cardsPage.openPage()
                .openTask("New issue E2E")
                .checkAppearWindow()
                .checkFieldName("New issue E2E")
                .checkFieldDescription("создание тестовой задачи")
                .checkFieldProject("Редизайн карточки товара")
                .checkFieldPriority("Medium")
                .checkFieldStatus("Backlog")
                .checkFieldExecutor("Александра Ветрова");
    }
}
