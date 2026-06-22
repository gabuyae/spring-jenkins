package io.github.gabuyae.jenkins;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * @author Efgie Gabuya
 * @since 2026 Jun 22
 **/
@SpringBootTest
public class SpringJenkinsApplicationTest {

    @Test
    public void contextLoads() {
        assertNotNull(SpringJenkinsApplicationTest.class);
    }

    @Test
    public void applicationClassExists() {
        assertNotNull(SpringJenkinsApplication.class);
    }
}

