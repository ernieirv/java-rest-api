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
    String baseUrl = "https://dummyjson.com/products";
    int page = sc.nextInt();
    int limit = 20;
    int skip = limit*(page-1);
    sc.close();
    String url = baseUrl + "?limit=" + limit + "&skip=" + skip;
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


        System.out.println(status);
        System.out.println(body);
        System.out.println(url);
    }
}