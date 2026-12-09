package dev.softwarefactory.pilot;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.json.JsonCompareMode;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GreetingController.class)
class GreetingControllerTests {

	@Autowired
	private MockMvc mvc;

	@Test
	void returnsDefaultGreeting() throws Exception {
		mvc.perform(get("/api/greeting"))
				.andExpect(status().isOk())
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(content().json("""
						{"message":"Ahoj!"}
						""", JsonCompareMode.STRICT));
	}

	@Test
	void returnsPersonalizedGreeting() throws Exception {
		mvc.perform(get("/api/greeting").queryParam("name", "Jana"))
				.andExpect(status().isOk())
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(content().json("""
						{"message":"Ahoj, Jana!"}
						""", JsonCompareMode.STRICT));
	}

	@Test
	void rejectsEmptyName() throws Exception {
		mvc.perform(get("/api/greeting").queryParam("name", ""))
				.andExpect(status().isBadRequest());
	}

	@Test
	void acceptsNameWithExactly50Characters() throws Exception {
		mvc.perform(get("/api/greeting").queryParam("name", "a".repeat(50)))
				.andExpect(status().isOk());
	}

	@Test
	void rejectsNameWith51Characters() throws Exception {
		mvc.perform(get("/api/greeting").queryParam("name", "a".repeat(51)))
				.andExpect(status().isBadRequest());
	}
}
