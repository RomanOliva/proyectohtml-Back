package com.example.ms_warframe;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(properties = "app.jwt.secret=clave-solo-para-pruebas-de-al-menos-32-caracteres")
@ActiveProfiles("local")
class MsWarframeApplicationTests {

	@Test
	void contextLoads() {
	}

}
