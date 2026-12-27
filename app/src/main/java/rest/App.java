package rest;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
import com.fasterxml.jackson.databind.ObjectMapper;

public class App {
   public static void main(String[] args) throws IOException, InterruptedException{
    HttpClient client = HttpClient.newHttpClient();
    ObjectMapper mapper = new ObjectMapper();
    Scanner sc = new Scanner(System.in);
    String baseUrl = "https://dummyjson.com/products/";
    int id = sc.nextInt();
    String url = baseUrl + id;
    sc.close();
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
    
    Product product = mapper.readValue(body, Product.class);
    System.out.println("Status: " + status);
    System.out.println("id: " + product.id);
    System.out.println("Title: " + product.title);
    System.out.println("Rating: " + product.rating);
    System.out.println("Price: " + product.price);
    }
}