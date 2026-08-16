package com.example.categoryview.data.model;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ProductsTest {

  @Test
  public void constructorAndAccessorsPreserveCatalogFields() {
    Products product =
        new Products(
            "Sunset",
            "Oil on canvas",
            "15000",
            "https://example.com/img.jpg",
            "Paintings",
            "pid-1",
            "Jan 01, 2026",
            "10:00:00 am");

    assertEquals("Sunset", product.getPname());
    assertEquals("Oil on canvas", product.getDescription());
    assertEquals("15000", product.getPrice());
    assertEquals("Paintings", product.getCategory());
    assertEquals("pid-1", product.getPid());
  }
}
