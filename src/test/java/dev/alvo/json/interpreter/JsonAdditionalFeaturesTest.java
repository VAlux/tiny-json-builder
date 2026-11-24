package dev.alvo.json.interpreter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static dev.alvo.json.JsonBuildingDSL.*;

class JsonAdditionalFeaturesTest {

  @Test
  void testStringEscaping() {
    var tricky = "a\"b\\c\nd\te\bf\rg\f\u0001"; // contains quotes, backslash, control chars
    var json = json(field("s", string(tricky)));
    var actual = new JsonToStringInterpreter().interpret(json).orElseThrow();
    // Expected: escaped JSON string
    var expected = "{\"s\":\"a\\\"b\\\\c\\nd\\te\\bf\\rg\\f\\u0001\"}";
    Assertions.assertEquals(expected, actual);
  }

  @Test
  void testNullValue() {
    var json = json(field("n", nullValue()));
    var actual = new JsonToStringInterpreter().interpret(json).orElseThrow();
    var expected = "{\"n\":null}";
    Assertions.assertEquals(expected, actual);
  }
}

