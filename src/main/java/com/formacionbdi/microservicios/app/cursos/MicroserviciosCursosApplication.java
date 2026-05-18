package com.formacionbdi.microservicios.app.cursos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

//La sugerencia: @EnableDiscoveryClient
//El IDE te sugiere cambiarlo por @EnableDiscoveryClient.
//¿La razón? @EnableEurekaClient es específica para Netflix Eureka. En versiones más recientes de Spring Cloud, 
//se prefiere usar la anotación genérica @EnableDiscoveryClient, que funciona con Eureka, Consul, Zookeeper, etc.
//@EnableEurekaClient en versiones más actuales ya no es requerido y se cambio por @EnableDiscoveryClient
@EnableDiscoveryClient
@SpringBootApplication
@EntityScan({"com.formacionbdi.microservicios.commons.alumnos.models.entity",
			 "com.formacionbdi.microservicios.app.cursos.models.entity"})
public class MicroserviciosCursosApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviciosCursosApplication.class, args);
	}

}
