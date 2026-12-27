package rest;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class App {
   public static void main(String[] args) throws IOException, InterruptedException{
    HttpClient client = HttpClient.newHttpClient();
    Scanner sc = new Scanner(System.in);
    String baseUrl = "https://dummyjson.com/products/";
    int id = sc.nextInt();
    sc.close();
    String url = baseUrl + id;
    URI address = URI.create(url);
    HttpRequest request = HttpRequest.newBuilder()
        .uri(address)
        .GET()
        .header("Accept", "application/json")
        .build();
    HttpResponse<String> response = client.send(
        request, 
        HttpResponse.BodyHandlers.ofString());

    int status = response.statusCode();
    String body = response.body();

    switch (status) {
        case 200 -> {
            System.out.println(status);
            System.out.println(body);
    }
        case 404 -> System.out.println("Product not found");
        default -> System.out.println(status);
    }
}
}