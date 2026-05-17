package fr.omnilog.omnibase_api;

import fr.omnilog.omnibase_api.utils.FileUtils;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class OmnibaseApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(OmnibaseApiApplication.class, args);
		FileUtils.createAppFolder();
		System.out.println("Encoded password (123456): " + new BCryptPasswordEncoder().encode("123456"));
	}
}
