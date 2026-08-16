package com.example.categoryview.data.model;

/**
 * Firebase user/admin account. Property names ({@code Name}, {@code Phone}, {@code Password}) match
 * the existing database documents.
 */
public class Users {

  private String Name;
  private String Phone;
  private String Password;

  public Users() {}

  public Users(String name, String phone, String password) {
    Name = name;
    Phone = phone;
    Password = password;
  }

  public String getName() {
    return Name;
  }

  public void setName(String name) {
    Name = name;
  }

  public String getPhone() {
    return Phone;
  }

  public void setPhone(String phone) {
    Phone = phone;
  }

  public String getPassword() {
    return Password;
  }

  public void setPassword(String password) {
    Password = password;
  }
}
