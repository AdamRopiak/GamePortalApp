package com.gameportalapp.infrastructure.util;

import org.jsoup.Jsoup;

public class HtmlTagClean {
    public static String cleanHtmlDescription(String rawHtml) {
        if (rawHtml == null || rawHtml.isBlank()) {
            return rawHtml;
        }
        return Jsoup.parse(rawHtml).text().trim();
    }
}
