package rest;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductResponse {
    public List<Product> products;
    public int total;
    public int skip;
    public int limit;
}
