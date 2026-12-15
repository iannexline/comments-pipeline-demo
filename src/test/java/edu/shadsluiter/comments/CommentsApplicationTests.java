package edu.shadsluiter.comments;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CommentsApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void intentionalCiFailure() {
		assertTrue(false, "Intentional CST-323 CI failure");
	}

}