package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.CardsPage;

@Tag("search")
public class TaskSearchTest extends TestBase {
    CardsPage cardsPage = new CardsPage();

    @Test
    @DisplayName("Поиск задачи по названию")
    public void testSearchTaskByName() {
        cardsPage.openPage()
                .searchTask("New issue E2E")
                .checkSearchByName("New issue E2E");
    }

    @Test
    @DisplayName("Поиск задачи по статусу")
    public void testSearchTaskByStatus() {
        cardsPage.openPage()
                .searchByStatus("InProgress")
                .checkSearchByStatus("InProgress");
    }

    @Test
    @DisplayName("Поиск задачи по доске")
    public void testSearchTaskByBoard() {
        cardsPage.openPage()
                .searchByBoard("Миграция на новую БД")
                .checkSearchByBoard("Миграция на новую БД");
    }

    @Test
    @DisplayName("Поиск задачи по статусу и доске")
    public void testSearchTaskByBoardAndByStatus() {
        cardsPage.openPage()
                .searchByStatus("Backlog")
                .searchByBoard("Миграция на новую БД")
                .checkSearchByStatus("Backlog")
                .checkSearchByBoard("Миграция на новую БД");
    }
}
