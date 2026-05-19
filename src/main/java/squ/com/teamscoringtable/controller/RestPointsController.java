package squ.com.teamscoringtable.controller;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class RestPointsController {
    @PostMapping("/calculate")
    public Map<String, Integer> calculatePoints(@RequestBody Map<String, Integer> data) {
        int won = data.getOrDefault("won", 0);
        int drawn = data.getOrDefault("drawn", 0);
        int lost = data.getOrDefault("lost", 0);
        int played = won + drawn + lost;
        int points = won * 3 + drawn;

        Map<String, Integer> result = new HashMap<>();
        result.put("played", played);
        result.put("points", points);
        return result;
    }
}
