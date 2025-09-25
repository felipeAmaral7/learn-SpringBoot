package com.learnspring.screenmatch;

import com.learnspring.screenmatch.model.DadosSerie;
import com.learnspring.screenmatch.service.ConsumoAPI;
import com.learnspring.screenmatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		ConsumoAPI consumoAPI = new ConsumoAPI();
		String uri = "https://www.omdbapi.com/?t=peaky+blinders&apikey=153d0114";
		String json = consumoAPI.getDate(uri);
		ConverteDados converteDados = new ConverteDados();
		DadosSerie dadosSerie = converteDados.getDate(json, DadosSerie.class);
		System.out.println(dadosSerie);
	}
}
