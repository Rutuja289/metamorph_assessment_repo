package nasa.example.nasa.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ApodService {

    private static final String APOD_URL = "https://api.nasa.gov/planetary/apod?api_key=%s";
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${nasa.api.key}")
    private String apiKey;

    @Cacheable("apod")
    public Object getTodayApod() {
        return restTemplate.getForObject(String.format(APOD_URL, apiKey), Object.class);
    }

    @Cacheable(value = "apod", key = "#date")
    public Object getApodByDate(String date) {
        String url = String.format(APOD_URL + "&date=%s", apiKey, date);
        return restTemplate.getForObject(url, Object.class);
    }
}
