package dev.softwarefactory.pilot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class GreetingController {

	@GetMapping("/api/greeting")
	Greeting greeting() {
		return new Greeting("Ahoj!");
	}

	record Greeting(String message) {
	}
}
