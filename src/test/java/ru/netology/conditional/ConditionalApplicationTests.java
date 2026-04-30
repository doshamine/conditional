package ru.netology.conditional;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
@Testcontainers
class ConditionalApplicationTests {
    @Autowired
    TestRestTemplate restTemplate;

    @Container
    private static final GenericContainer<?> devContainer = new GenericContainer<>("devapp:latest")
        .withExposedPorts(8080);
    @Container
    private static final GenericContainer<?> prodContainer = new GenericContainer<>("prodapp:latest")
        .withExposedPorts(8081);

    @Test
    void testDevContainer() {
        String url = "http://localhost:" + devContainer.getFirstMappedPort() + "/profile";
        String expected = "Current profile is dev";

        ResponseEntity<String> forEntity = restTemplate.getForEntity(url, String.class);

        assertEquals(expected, forEntity.getBody());
    }

    @Test
    void testProdContainer() {
        String url = "http://localhost:" + prodContainer.getFirstMappedPort() + "/profile";
        String expected = "Current profile is production";

        ResponseEntity<String> forEntity = restTemplate.getForEntity(url, String.class);

        assertEquals(expected, forEntity.getBody());
    }
}
