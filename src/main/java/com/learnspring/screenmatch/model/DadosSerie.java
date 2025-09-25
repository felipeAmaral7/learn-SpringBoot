package com.learnspring.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

//ignora os que eu nao passei como parametro
@JsonIgnoreProperties(ignoreUnknown = true)
//Ele procura na minha API o nome "totalSeasons" e me retorna com o meu proprio nome "seasons".
//podemos colocar mais de um parametro para ele procurar
public record DadosSerie(
        @JsonAlias("Title") String title,
        @JsonAlias("totalSeasons") Integer seasons,
        @JsonAlias("imdbRating") String rating
){}