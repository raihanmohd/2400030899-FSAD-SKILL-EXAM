package com.klef.fsad.exam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FsadExamApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(FsadExamApplication.class, args);
        spring.datasource.url=jdbc:mysql://localhost:3306/fsadexam
        	spring.datasource.username=root
        	spring.datasource.password=Raihan@010

        	spring.jpa.hibernate.ddl-auto=update
        	spring.jpa.show-sql=true
        	spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

        	server.port=8080
    }
}