package nasa.example.nasa.controller;

import nasa.example.nasa.service.ApodService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/apod")
public class ApodController {

    private final ApodService apodService;

    public ApodController(ApodService apodService) {
        this.apodService = apodService;
    }

    @GetMapping("/today")
    public Object getTodayApod() {
        return apodService.getTodayApod();
    }

    @GetMapping
    public Object getApodByDate(@RequestParam String date) {
        return apodService.getApodByDate(date);
    }
}
