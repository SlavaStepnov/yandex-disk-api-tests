import base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.ConsoleUtils;

import static constants.HttpStatusCodes.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FolderTests extends BaseTest {

    @Test
    @DisplayName("Получение метаинформации папки, метод GET")
    public void getFolderInfoTest() {

        client.getResourceInfo(testFolderPath);
        assertEquals(OK, client.getStatusCode());
        assertEquals("dir", client.getResourceType());

        ConsoleUtils.success("Тест пройден!");
    }

    @Test
    @DisplayName("Создание папки и проверка её существования, метод PUT")
    public void createFolderTest() {
        // Создание папки происходит в BaseTest

        assertEquals(CREATED, client.getStatusCode());

        ConsoleUtils.success("Тест пройден!");
    }

    @Test
    @DisplayName("Удаление папки и проверка её отсутствия, метод DELETE")
    public void deleteFolderTest() {

        client.deleteResource(testFolderPath, true);
        assertEquals(NO_CONTENT, client.getStatusCode());

        client.getResourceInfo(testFolderPath);
        assertEquals(NOT_FOUND, client.getStatusCode());

        ConsoleUtils.success("Тест пройден!");
    }

    @Test
    @DisplayName("Проверка переноса пустой папки, метод POST")
    public void moveFolderTest() {

        // 1. Создаю папку для переноса
        String fromPath = "folder_to_move_autotest";
        client.createFolder(fromPath);

        // 2. Создаю адрес и переношу папку
        String pathToMove = uniquePath(fromPath);
        client.moveFolder(fromPath, pathToMove);

        int moveStatusCode = client.getStatusCode();

        // 3. Проверка на случай неудачи переноса, чтобы удалить созданную папку
        if (moveStatusCode != CREATED && client.folderExists(fromPath)) {
            ConsoleUtils.warning("Очистка: удаляем исходную папку " + fromPath);
            client.deleteResource(fromPath, true);
        }

        // 4. Проверка переноса
        assertEquals(CREATED, moveStatusCode);

        // 5. Проверка отсутствия папки по старому адресу
        client.getResourceInfo(fromPath);
        assertEquals(NOT_FOUND, client.getStatusCode());

        // 6. Проверка присутствия по новому адресу
        client.getResourceInfo(pathToMove);
        assertEquals(OK, client.getStatusCode());
        assertEquals("dir", client.getResourceType());

        ConsoleUtils.success("Тест пройден!");
    }
}
