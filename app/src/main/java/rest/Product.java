package rest;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Product{
    public int id;
    public String title;
    public BigDecimal price;
    public double rating;
}
