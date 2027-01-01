package com.nttdatacasestudy.web;

/** Makes stored text safe to print inside an HTML page or a quoted attribute. */
public final class Html {

  private Html() {}

  /**
   * Replaces the characters that could end the text and start a tag, an attribute or an
   * entity. Anyone can register, so nothing from the database may be printed without this.
   *
   * @param value any value; null prints as an empty string
   */
  public static String escape(Object value) {
    if (value == null) {
      return "";
    }
    String text = value.toString();
    StringBuilder out = new StringBuilder(text.length() + 16);
    for (int i = 0; i < text.length(); i++) {
      char c = text.charAt(i);
      switch (c) {
        case '&' -> out.append("&amp;");
        case '<' -> out.append("&lt;");
        case '>' -> out.append("&gt;");
        case '"' -> out.append("&quot;");
        case '\'' -> out.append("&#39;");
        default -> out.append(c);
      }
    }
    return out.toString();
  }
}
