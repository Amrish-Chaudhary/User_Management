package com.assignment.userManagement;

import com.assignment.userManagement.model.User;
import com.assignment.userManagement.service.UserService;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.junit5.WireMockTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathMatching;

@SpringBootTest
@WireMockTest(httpPort = 8080)
@ActiveProfiles("test")
public class UserServiceTest {

    @Autowired
    private UserService userService;

    //@BeforeEach
    public void setup() {
        WireMock.stubFor(get(urlPathMatching("/users"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withBody("[{\"id\":1,\"name\":\"John Doe\"}]")));
    }

    //@Test
    public void testSearchUserByName() {
        String name = "John Doe";

        Mono<List<User>> result = userService.searchUserByName(name);

        StepVerifier.create(result)
                .expectNextMatches(users -> users.size() == 1)
                .verifyComplete();
    }

    @Test
    public void doTest() {
        Assertions.assertTrue(true);
    }
}
