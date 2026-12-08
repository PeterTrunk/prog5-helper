package hu.mik.pte.prog5.zh;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(info =@Info(
	title ="zh2gyak course app",
	version="v1",
	description = "Courses, students and their connections",
	contact = @Contact(name = "Prog5 seminar"),
	license = @License(name = "MIT", url = "https://opensource.org/licenses/MIT")))
@SpringBootApplication
public class ZhApplication {

	public static void main(String[] args) {
		SpringApplication.run(ZhApplication.class, args);
	}

}
