package CounterPackage;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CounterController {

    private Counter counter = new Counter(1, 0);

    @GetMapping("/counter")
    public Counter getCounter() {
        return counter;
    }
}

