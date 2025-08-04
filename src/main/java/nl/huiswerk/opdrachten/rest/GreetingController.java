package nl.huiswerk.opdrachten.dto;
import nl.huiswerk.opdrachten.Service.NumberChecker;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    private static final Integer template = 1;
    private final AtomicLong counter = new AtomicLong();

    @GetMapping("/number")
    public Greeting checkEvenOrOdd(@RequestParam(defaultValue = "1") Integer inputvalue) {
        String result = NumberChecker.checkEvenOrOdd(inputvalue);
        return new Greeting(counter.incrementAndGet(), result);
    }
}