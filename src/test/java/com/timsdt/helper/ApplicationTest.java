package com.timsdt.helper;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;
import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.jsoup.Jsoup;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ApplicationTest {

    @Test
    void bundledDependenciesAreAvailable() throws Exception {
        assertEquals("Simple", StringUtils.capitalize("simple"));
        assertEquals("hello world", StringSubstitutor.replace("hello ${target}", Map.of("target", "world")));
        assertEquals("hi", Jsoup.parse("<p>hi</p>").text());

        ObjectMapper mapper = new ObjectMapper();
        assertEquals("{\"ok\":true}", mapper.writeValueAsString(Map.of("ok", true)));

        try (PDDocument doc = new PDDocument()) {
            assertEquals(0, doc.getNumberOfPages());
        }

        assertNotNull(HttpClient.class);
        assertNotNull(WebDriver.class);
    }

    @Test
    void mainRunsWithoutError() {
        Application.main(new String[0]);
    }
}
