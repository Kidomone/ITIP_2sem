package example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Movie {
    private static final Logger log = LogManager.getLogger(Movie.class);
    private static final ObjectMapper mapper = new ObjectMapper();
    
    private String title;
    private int year;

    public Movie() {}
    public Movie(String title, int year) { this.title = title; this.year = year; }
    
    public String getTitle() { return title; }
    public int getYear() { return year; }

    public static void demonstrateJson() throws Exception {
        Movie movie = new Movie("Knives Out", 2019);
        
        String json = mapper.writeValueAsString(movie);
        log.info("JSON: {}", json);
        
        Movie movie2 = mapper.readValue(json, Movie.class);
        log.info("Object: {} ({})", movie2.getTitle(), movie2.getYear());
    }
}