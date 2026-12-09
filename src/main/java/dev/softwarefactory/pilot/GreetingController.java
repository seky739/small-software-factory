package dev.softwarefactory.pilot;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
class GreetingController {

	@GetMapping("/api/greeting")
	Greeting greeting(@RequestParam(name = "name", required = false) String name) {
		if (name == null) {
			return new Greeting("Ahoj!");
		}
		if (name.isEmpty() || name.codePointCount(0, name.length()) > 50) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name must contain 1 to 50 characters");
		}
		return new Greeting("Ahoj, " + name + "!");
	}

	record Greeting(String message) {
	}
}
