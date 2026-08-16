package com.example.categoryview.data.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class CartTest {

  @Test
  public void cartLineStoresPidNamePriceAndDiscount() {
    Cart cart = new Cart("p1", "Print", "20000", "");
    assertEquals("p1", cart.getPid());
    assertEquals("Print", cart.getPname());
    assertEquals("20000", cart.getPrice());
    assertEquals("", cart.getDiscount());
    cart.setDiscount("10");
    assertEquals("10", cart.getDiscount());
  }

  @Test
  public void emptyConstructorIsFirebaseCompatible() {
    Cart cart = new Cart();
    assertNull(cart.getPid());
  }
}
