package com.scraper.book_scraper_app;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ScraperService {

    public List<Book> scrapeBooks(String url) {
        // The URL of the site we are scraping
        //String url = "http://books.toscrape.com/";
        // An empty list to store our com.scraper.book_scraper_app.Book objects
        List<Book> books = new ArrayList<>();

        try {
            // Connect to the website and get the HTML document
            // We add a userAgent to mimic a real browser visit
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/108.0.0.0 Safari/537.36")
                    .get();

            // Use the CSS selector from Day 1 to find all book containers
            Elements bookElements = doc.select("article.product_pod");

            // Loop through each book container element found
            for (Element bookElement : bookElements) {
                // Use the selectors from Day 1 to get the title
                String title = bookElement.select("h3 a").attr("title");

                // Get the price, remove the '£' symbol, and convert to a double
                String priceStr = bookElement.select("p.price_color").text().replace("£", "");
                double price = Double.parseDouble(priceStr);

                // Get the stock status
                String stockStatus = bookElement.select("p.instock.availability").text();

                // Create a new com.scraper.book_scraper_app.Book object and add it to our list
                books.add(new Book(title, price, stockStatus));
            }

        } catch (IOException e) {
            // If anything goes wrong with the connection, print the error
            e.printStackTrace();
        }

        // Return the list of books we scraped
        return books;
    }
}