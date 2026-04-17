package Production.ERP;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication(
	    exclude = {
	        DataSourceAutoConfiguration.class,
	        HibernateJpaAutoConfiguration.class
	    }
	)
@RestController
public class ErpApplication {

	public static void main(String[] args) {
		SpringApplication.run(ErpApplication.class, args);
	}
	
	@GetMapping("/hello")
	public String  hello() {
		
		return "Hello guys";
	}

}
