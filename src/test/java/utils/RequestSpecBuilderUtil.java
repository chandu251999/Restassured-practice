package utils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.io.*;

public class RequestSpecBuilderUtil {

    public static RequestSpecification req;
    public RequestSpecification getRequestSpec() throws IOException {

        if(req == null) {
            PrintStream log = new PrintStream(new FileOutputStream("loggint.txt"));
            req = new RequestSpecBuilder().setBaseUri(GlobalPropertiesUtil.getBaseUrl("baseUrl"))
                    .addQueryParam("key", "qaclick123")
                    .addFilter(RequestLoggingFilter.logRequestTo(log))
                    .addFilter(ResponseLoggingFilter.logResponseTo(log))
                    .setContentType(ContentType.JSON).build();
            return req;
        }
        return req;
    }
}
