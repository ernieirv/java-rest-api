package rest;

import java.io.IOException;
import java.math.BigDecimal;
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
    String baseUrl = "https://dummyjson.com/products";

    ProductCreateRequest prodcreate = new ProductCreateRequest();
    prodcreate.title = "Laptop";
    prodcreate.price = new BigDecimal("999.99");
    prodcreate.description = "Apple Air Macbook";   
    String json = mapper.writeValueAsString(prodcreate);
    
    HttpRequest post = HttpRequest.newBuilder()
        .uri(URI.create("https://dummyjson.com/products/add"))
        .header("Accept", "application/json")
        .header("Content-type", "application/json")
        .POST(HttpRequest.BodyPublishers.ofString(json))
        .build();
    HttpResponse<String> responseSend = client.send(
        post,
        HttpResponse.BodyHandlers.ofString());
    int stat = responseSend.statusCode();
    String result = responseSend.body();
    System.out.println("status: " + stat);
    System.out.println("Body: " + result);

    int limit = sc.nextInt();
    int skip = sc.nextInt();
    String url = baseUrl + "?limit=" + limit + "&skip=" + skip;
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
    
    if (status == 200) {
    ProductResponse prods = mapper.readValue(body, ProductResponse.class);
    prods.products.forEach(prod -> {
        System.out.println("ID: " + prod.id);
        System.out.println("Title: " + prod.title);
        System.out.println("Price: " + prod.price);
        System.out.println("Rating: " + prod.rating);
        System.out.println();
    });
        System.out.println("total: " + prods.total);
        System.out.println("skip: " + prods.skip);
        System.out.println("limit: " + prods.limit);
    } else {
            System.out.println(status);
        }
    }
}