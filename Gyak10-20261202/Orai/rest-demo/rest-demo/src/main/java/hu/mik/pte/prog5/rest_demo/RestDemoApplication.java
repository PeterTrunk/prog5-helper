package hu.mik.pte.prog5.rest_demo;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
		title = "Library API",
		version = "v1",
		description = "Authors, books and genres of the seminar library.",
		contact = @Contact(name = "Prog5 seminar"),
		license = @License(name = "MIT", url = "https://opensource.org/licenses/MIT")))
public class RestDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestDemoApplication.class, args);
	}

}
