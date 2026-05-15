package me.zinch.itmo.pageobject.common;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Stream;

public class CookieParser {
    public void setCookieFromResources(WebDriver driver, String filename) {
        if (driver == null || filename == null) {
            throw new IllegalArgumentException("Driver or filename is null");
        }

        try (InputStream is = getClass().getClassLoader().getResourceAsStream(filename)) {
            if (is == null) {
                throw new FileNotFoundException("Resource " + filename + " not found");
            }

            try (InputStreamReader isr = new InputStreamReader(is, StandardCharsets.UTF_8);
                 BufferedReader reader = new BufferedReader(isr)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (Stream.of("#", " ", "\n", "\r").anyMatch(line::startsWith) || line.length() == 0) continue;
                    var cookie = Arrays.stream(line.split("\t"))
                            .toList();
                    var key = cookie.get(5);
                    var value = cookie.get(6);
                    var domain = cookie.get(0);
                    var includeSubdomain = cookie.get(1);
                    var path = cookie.get(2);
                    var secure = cookie.get(3);
                    var expires = cookie.get(4);
                    driver.manage().addCookie(new Cookie(
                            key,
                            value,
                            domain,
                            path,
                            new Date(Long.parseLong(expires) * 1000),
                            true,
                            Boolean.parseBoolean(secure)
                    ));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
