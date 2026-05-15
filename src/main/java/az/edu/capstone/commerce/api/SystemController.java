package az.edu.capstone.commerce.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/system")
public class SystemController {

    @GetMapping("/thread")
    public Map<String, Object> thread() {
        Thread current = Thread.currentThread();
        return Map.of(
                "threadName", current.getName(),
                "virtual", current.isVirtual()
        );
    }
}
