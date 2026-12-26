package rest;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class App {
   public static void main(String[] args) throws IOException, InterruptedException{
    HttpClient client = HttpClient.newHttpClient();

    String url = "https://dummyjson.com/products/1";
    URI address = URI.create(url);

    HttpRequest request = HttpRequest.newBuilder()
        .uri(address)
        .GET()
        .header("Accept", "application/json")
        .build();

    HttpResponse<String> response = client.send(
        request,
        HttpResponse.BodyHandlers.ofString()
    );

    int status = response.statusCode();
    String body = response.body();

    System.out.println(status);
    System.out.println(body);
    System.out.println(response.headers());
   }
}
