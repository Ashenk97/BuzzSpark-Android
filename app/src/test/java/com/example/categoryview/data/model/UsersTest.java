package com.example.categoryview.data.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class UsersTest {

  @Test
  public void noArgConstructorLeavesFieldsNull() {
    Users users = new Users();
    assertNull(users.getName());
    assertNull(users.getPhone());
    assertNull(users.getPassword());
  }

  @Test
  public void settersRoundTripFirebaseFields() {
    Users users = new Users("Ada", "0771234567", "secret");
    assertEquals("Ada", users.getName());
    assertEquals("0771234567", users.getPhone());
    assertEquals("secret", users.getPassword());

    users.setName("Grace");
    users.setPhone("011");
    users.setPassword("pw");
    assertEquals("Grace", users.getName());
    assertEquals("011", users.getPhone());
    assertEquals("pw", users.getPassword());
  }
}
