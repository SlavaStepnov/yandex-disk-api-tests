package spec;

import config.ConfigProvider;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpecifications {

    private static final ConfigProvider config = ConfigProvider.getInstance();

    public static RequestSpecification authSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(config.getBaseUri())
                .setContentType("application/json")
                .addHeader("Authorization", config.getToken())
                .build();
    }
}
