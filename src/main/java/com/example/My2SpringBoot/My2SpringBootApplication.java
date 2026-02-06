package com.example.My2SpringBoot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@SpringBootApplication
public class My2SpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(My2SpringBootApplication.class, args);
	}

}
@Controller
class Students
{
      @RequestMapping("demo1")
	  public String demo1()
	  {
			return "demo1";
	  }
}