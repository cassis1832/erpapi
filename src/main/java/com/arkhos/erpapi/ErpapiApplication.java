package com.arkhos.erpapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import com.arkhos.erpapi.models.Usuario;

@SpringBootApplication
@EntityScan(basePackageClasses = {ErpapiApplication.class, Usuario.class})
public class ErpapiApplication {

    public static void main(String[] args) {

        SpringApplication.run(ErpapiApplication.class, args);
    }

}
