package Projet_Java.Application;

import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MySpringApplication {

	public static void main(String[] args) {
		Application.launch(JavaFXApplication.class, args);
	}

}
