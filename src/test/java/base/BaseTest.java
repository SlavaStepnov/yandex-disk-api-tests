package base;

import client.YandexDiskClient;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import utils.ConsoleUtils;

public class BaseTest {

    protected YandexDiskClient client;
    protected String testFolderPath;
    protected String currentTestName;

    @BeforeEach
    public void setUp(TestInfo testInfo) {
        ConsoleUtils.separator();
        ConsoleUtils.step("НАСТРОЙКА ТЕСТА");

        currentTestName = testInfo.getDisplayName();

        client = new YandexDiskClient();
        testFolderPath = uniqueName();
        client.createFolder(testFolderPath);

        ConsoleUtils.separator();
        ConsoleUtils.step("НАЧАЛО ТЕСТА: " + currentTestName);
    }

    @AfterEach
    public void tearDown() {
        ConsoleUtils.step("ОКОНЧАНИЕ ТЕСТА: " + currentTestName);
        ConsoleUtils.separator();
        ConsoleUtils.step("ОЧИСТКА ПОСЛЕ ТЕСТА");

        if (client == null || testFolderPath == null) {
            ConsoleUtils.warning("Очистка невозможна");
            return;
        }

        if (!client.folderExists(testFolderPath)) {
            ConsoleUtils.info("Папка уже удалена: " + testFolderPath);
            return;
        }

        try {
            client.deleteResource(testFolderPath, true);
        } catch (RuntimeException e) {
            ConsoleUtils.error("Ошибка при очистке: " + e.getMessage());
        }

        ConsoleUtils.separator();
    }

    // Метод для создания уникальных имён
    protected String uniqueName() {
        return "folder_autotest_" + System.currentTimeMillis();
    }

    // Метод для склейки адресов
    protected String uniquePath(String prefix) {
        return testFolderPath + "/" + prefix;
    }
}
