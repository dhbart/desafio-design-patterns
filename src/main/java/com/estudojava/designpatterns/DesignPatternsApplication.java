package com.estudojava.designpatterns;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class DesignPatternsApplication {

    public static void main(String[] args)    {
        //throws} IOException, InterruptedException {
        SpringApplication.run(com.estudojava.designpatterns.DesignPatternsApplication.class, args);


        /*Aqui abaixo é o exercício do desafio seven day of code Day1

        var pagina = 1;

        String apiKey = System.getenv("TMDB_API_KEY");

        if (apiKey == null) {
            throw new RuntimeException("API KEY não encontrada!");
        }

        for (pagina = 1; pagina <= 10; pagina++) {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.themoviedb.org/3/movie/popular?language=pt-BR&page="+pagina+"&api_key="+apiKey))
                    .header("accept", "application/json")
                    //.headers("api_key", apiKey)
                    .method("GET", HttpRequest.BodyPublishers.noBody())
                    .build();
            HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println(response.body());
        }

        */
    }

}
