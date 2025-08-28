package com.scraper.book_scraper_app;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ScraperServiceTest {

    @Test // Marks this method as a test
    void testScrapeBooks() {
        // 1. Arrange: Set up the test
        ScraperService scraperService = new ScraperService();
        // This is the URL to a page with a known number of books (20)
        String testUrl = "http://books.toscrape.com/";

        // 2. Act: Run the method we want to test
        List<Book> result = scraperService.scrapeBooks(testUrl);

        // 3. Assert: Check if the result is what we expect
        assertNotNull(result); // Check that the list is not null
        assertEquals(20, result.size()); // Check that the list has exactly 20 books

        // Check the details of the first book
        Book firstBook = result.get(0);
        assertEquals("A Light in the Attic", firstBook.getTitle());
        assertEquals(51.77, firstBook.getPrice());
    }
}