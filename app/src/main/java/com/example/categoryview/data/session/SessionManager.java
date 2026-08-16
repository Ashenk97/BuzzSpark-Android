package com.example.categoryview.data.session;

import com.example.categoryview.data.model.Users;

/**
 * In-memory session for the currently signed-in customer. Replaces the legacy {@code Prevalent}
 * holder without changing how login stores the user object.
 */
public final class SessionManager {

  public static Users currentOnlineUser;

  private SessionManager() {}
}
