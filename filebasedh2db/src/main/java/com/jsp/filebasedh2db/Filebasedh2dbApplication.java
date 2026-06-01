package com.jsp.filebasedh2db;

import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jsp.filebasedh2db.entity.Vechile;
import com.jsp.filebasedh2db.repo.VechileDao;

@SpringBootApplication
public class Filebasedh2dbApplication {

	public static void main(String[] args) {
	//	SpringApplication.run(Filebasedh2dbApplication.class, args);
		ConfigurableApplicationContext cac=SpringApplication.run(Filebasedh2dbApplication.class, args);
		VechileDao repo=cac.getBean(VechileDao.class);
		
		Vechile v1=new Vechile(101,"M5","blue","30000000");
		Vechile v2=new Vechile(102,"M4","red","20000000");
		
		repo.saveAll(Arrays.asList(v1,v2));
	}

}
