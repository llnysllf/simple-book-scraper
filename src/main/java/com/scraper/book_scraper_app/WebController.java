package com.scraper.book_scraper_app;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import java.util.List;

@Controller // Tells Spring this class handles web requests
public class WebController {

    @GetMapping("/") // Maps requests to the homepage URL ("/") to this method
    public String getHomepage() {
        return "index"; // Tells Spring to render the "index.html" template
    }

    @PostMapping("/scrape")
    public String scrapeWebsite(@RequestParam("url") String url, Model model) {
        try {
            // 1. Create an instance of our scraper
            ScraperService scraperService = new ScraperService();

            // 2. Call the scraper to get the data
            List<Book> scrapedBooks = scraperService.scrapeBooks(url); // We'll need to update this method slightly

            // 3. Add the scraped data to the Model, so the view can access it
            model.addAttribute("books", scrapedBooks);

            // 4. Tell Spring to render the "results.html" template
            return "results";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "error";
        }
    }

}