package client;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import spec.RequestSpecifications;
import utils.ConsoleUtils;

import java.util.Map;

import static constants.HttpStatusCodes.*;

public class YandexDiskClient {

    private Response lastResponse;

    private void createFolderBaseRequest(String path) {
        ConsoleUtils.info("Создание папки по пути: " + path);

        lastResponse = RestAssured.given()
                .spec(RequestSpecifications.authSpec())
                .queryParam("path", path)
                .when()
                .put("/resources");

        ConsoleUtils.clientResponse(lastResponse.statusCode());

        if (lastResponse.statusCode() == CREATED) {
            ConsoleUtils.success("Папка создана: " + path);
        } else {
            ConsoleUtils.error("Не удалось создать папку: " + path);
            ConsoleUtils.error(getResponseAsString());
        }
    }

    private void getResourceBaseRequest(String path) {
        ConsoleUtils.info("Получение метаинформации о каталоге или файле: " + path);

        lastResponse = RestAssured.given()
                .spec(RequestSpecifications.authSpec())
                .queryParam("path", path)
                .when()
                .get("/resources");

        ConsoleUtils.clientResponse(lastResponse.statusCode());
    }

    private void deleteResourceBaseRequest(String path, boolean permanently) {
        ConsoleUtils.info("Удаление файла или папки: " + path);

        lastResponse = RestAssured.given()
                .spec(RequestSpecifications.authSpec())
                .queryParam("path", path)
                .queryParam("permanently", permanently)
                .when()
                .delete("/resources");

        ConsoleUtils.clientResponse(lastResponse.statusCode());

        if (lastResponse.statusCode() == NO_CONTENT || lastResponse.statusCode() == ACCEPTED) {
            ConsoleUtils.success("Ресурс удалён: " + path);
        } else {
            ConsoleUtils.error("Не удалось удалить ресурс: " + path);
            ConsoleUtils.error(getResponseAsString());
        }
    }

    private void moveResourceBaseRequest(String from, String pathTo) {
        ConsoleUtils.info("Перемещение папки с: " + from);

        lastResponse = RestAssured.given()
                .spec(RequestSpecifications.authSpec())
                .queryParams(Map.of("from", from, "path", pathTo))
                .when()
                .post("/resources/move");

        ConsoleUtils.clientResponse(lastResponse.statusCode());

        if (lastResponse.statusCode() == CREATED) {
            ConsoleUtils.success("Ресурс перемещён на: " + pathTo);
        } else {
            ConsoleUtils.error("Не удалось переместить ресурс: " + from);
            ConsoleUtils.error(getResponseAsString());
        }
    }

    public int getStatusCode() {
        return lastResponse != null ? lastResponse.statusCode() : -1;
    }

    public String getResourceType() {
        if (lastResponse != null && lastResponse.statusCode() == OK) {
            return lastResponse.jsonPath().getString("type");
        }
        return null;
    }

    public String getResponseAsString() {
        if (lastResponse != null && lastResponse.statusCode() != -1) {
            return lastResponse.asString();
        }
        return null;
    }

    public void createFolder(String path) {
        createFolderBaseRequest(path);
    }

    public void deleteResource(String path, boolean permanently) {
        deleteResourceBaseRequest(path, permanently);
    }

    public void getResourceInfo(String path) {
        getResourceBaseRequest(path);
    }

    public void moveFolder(String from, String pathTo) {
        moveResourceBaseRequest(from, pathTo);
    }

    public boolean folderExists(String path) {
        getResourceBaseRequest(path);
        return getStatusCode() == OK;
    }
}
