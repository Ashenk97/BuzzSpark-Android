package com.example.categoryview.util;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class InputValidatorTest {

  @Test
  public void emptyAndNullAreEmpty() {
    assertTrue(InputValidator.isEmpty(null));
    assertTrue(InputValidator.isEmpty(""));
    assertFalse(InputValidator.isEmpty("buzz"));
  }
}
