package nl.huiswerk.opdrachten.dto;
import nl.huiswerk.opdrachten.Service.NumberChecker;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    private final AtomicLong counter = new AtomicLong();

    @GetMapping("/number/{inputvalue}")
    public GreetingDTO checkEvenOrOdd(@PathVariable Integer inputvalue) {
        String result = NumberChecker.checkEvenOrOdd(inputvalue);
        counter.incrementAndGet();
        return new GreetingDTO(result);
    }
}