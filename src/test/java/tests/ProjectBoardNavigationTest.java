package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.CardsPage;

@Tag("board")
public class ProjectBoardNavigationTest extends TestBase {
    CardsPage cardsPage = new CardsPage();

    @Test
    @DisplayName("Переход на доску проекта")
    public void testMoveToBoard() {
        cardsPage.openPage()
                .openProjects()
                .openBoardsPage("Оптимизация производительности")
                .checkBoard("Оптимизация производительности");
    }
}
