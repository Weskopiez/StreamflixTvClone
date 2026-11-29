package com.example.streamflixbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@SpringBootApplication
@RestController
public class StreamflixBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(StreamflixBackendApplication.class, args);
    }

    @GetMapping("/api/catalog")
    public List<Map<String, String>> getCatalog() {
        return List.of(
            Map.of("id", "1", "title", "Stranger Things", "overview", "Mystery in Hawkins", "poster", "https://image.tmdb.org/t/p/w500/49WJfeN0moxb9IPfGn8AIqMGskD.jpg"),
            Map.of("id", "2", "title", "The Witcher", "overview", "Monster hunter destiny", "poster", "https://image.tmdb.org/t/p/w500/cWK2v9bIgF38f28q2f9N3d0x2Q2.jpg"),
            Map.of("id", "3", "title", "Cyberpunk: Edgerunners", "overview", "Survival in Night City", "poster", "https://image.tmdb.org/t/p/w500/xXpX0k1rNfN6z4q8uV1m6n2L4s.jpg"),
            Map.of("id", "4", "title", "Arcane", "overview", "Piltover and Zaun conflict", "poster", "https://image.tmdb.org/t/p/w500/fqldf2t8ztc9aiwn3k6mlX3tvRT.jpg")
        );
    }

    // --- Nuvio Addon Integration ---
    @GetMapping("/api/nuvio/addons")
    public List<Map<String, Object>> getNuvioAddons() {
        return List.of(
            Map.of(
                "id", "nuvio-core-addon",
                "name", "Nuvio Core Stream Provider",
                "type", "addon",
                "version", "1.0.0",
                "enabled", true,
                "endpoints", List.of("/api/nuvio/streams", "/api/nuvio/subtitles")
            ),
            Map.of(
                "id", "nuvio-plugin-torrents",
                "name", "Nuvio Torrent & Debrid Plugin",
                "type", "plugin-addon",
                "version", "2.1.0",
                "enabled", true,
                "supportedResolutions", List.of("1080p", "4K", "HDR")
            )
        );
    }

    @GetMapping("/api/nuvio/streams")
    public Map<String, Object> getNuvioStreams(@RequestParam String query) {
        return Map.of(
            "query", query,
            "addon", "nuvio-core-addon",
            "streams", List.of(
                Map.of("quality", "4K HDR", "provider", "Torrentio/Nuvio", "url", "https://example.com/stream1.m3u8"),
                Map.of("quality", "1080p", "provider", "DebridLink", "url", "https://example.com/stream2.m3u8")
            )
        );
    }
}
