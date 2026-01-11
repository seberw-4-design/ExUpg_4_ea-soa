package se.ltu.student.timeedit_canvas;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class TimeEditController {

    @Value("${timeedit.jsonUrl}")
    private String timeEditJsonUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/api/timeedit/raw")
    public String raw() {
        return restTemplate.getForObject(timeEditJsonUrl, String.class);
    }
}
