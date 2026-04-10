package com.challenge.immfly.common;

import com.challenge.immfly.ImmflyApplication;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.google.common.base.Charsets;
import com.google.common.io.Resources;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.io.IOException;

import static com.github.tomakehurst.wiremock.client.WireMock.serviceUnavailable;
import static com.google.common.io.Resources.getResource;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.DEFINED_PORT;

@AutoConfigureMockMvc
@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = ImmflyApplication.class, webEnvironment = DEFINED_PORT)
public abstract class WiremockIntegrationTestConfiguration {

    @Value("${wiremock.url}")
    private String wiremockUrl;

    @Value("${wiremock.port}")
    private int wiremockPort;

    @Autowired
    protected MockMvc mockMvc;

    protected WireMockServer wireMockServer;

    @BeforeEach
    protected void setUp() {
        wireMockServer = new WireMockServer(wiremockPort);
        wireMockServer.start();
        WireMock.configureFor(wiremockUrl, wiremockPort);
        stubDefaultResponseWithServiceUnavailable();
    }

    protected void stubDefaultResponseWithServiceUnavailable() {
        WireMock.stubFor(WireMock.any(WireMock.urlMatching(".*"))
                .atPriority(Integer.MAX_VALUE)
                .willReturn(serviceUnavailable()));
    }

    protected String loadStub(String fileName) throws IOException {
        return resourceToString("stubs/" + fileName);
    }

    private String resourceToString(String path) throws IOException {
        return Resources.toString(getResource(path), Charsets.UTF_8);
    }

    @AfterEach
    void stopWireMockServer() {
        wireMockServer.stop();
    }

}
