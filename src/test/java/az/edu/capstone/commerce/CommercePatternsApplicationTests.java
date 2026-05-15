package az.edu.capstone.commerce;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "commerce.fulfillment.failure-rate=0",
        "spring.data.redis.port=6399"
})
class CommercePatternsApplicationTests {

    @Test
    void contextLoads() {
    }
}
