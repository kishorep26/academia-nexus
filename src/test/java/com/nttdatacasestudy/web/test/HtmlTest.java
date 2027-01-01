package com.nttdatacasestudy.web.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.nttdatacasestudy.web.Html;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

class HtmlTest {

  @Test
  void markupBecomesPlainText() {
    assertEquals("&lt;script&gt;alert(1)&lt;/script&gt;", Html.escape("<script>alert(1)</script>"));
    assertEquals("&quot; onfocus=&#39;x&#39;", Html.escape("\" onfocus='x'"));
    assertEquals("R&amp;D", Html.escape("R&D"));
  }

  @Test
  void ordinaryValuesAreUnchanged() {
    assertEquals("Bengaluru, 560001", Html.escape("Bengaluru, 560001"));
    assertEquals("42", Html.escape(42));
    assertEquals("", Html.escape(null));
  }

  /** A page that prints a value without escaping it fails the build. */
  @Test
  void everyPrintedValueInThePagesIsEscaped() throws IOException {
    Pattern printed = Pattern.compile("<%=(.*?)%>", Pattern.DOTALL);
    List<String> unsafe = new ArrayList<>();
    try (Stream<Path> files = Files.list(Path.of("src/main/webapp"))) {
      for (Path file : files.filter(f -> f.toString().endsWith(".jsp")).toList()) {
        Matcher matcher = printed.matcher(Files.readString(file));
        while (matcher.find()) {
          if (!matcher.group(1).strip().startsWith("Html.escape(")) {
            unsafe.add(file.getFileName() + ": " + matcher.group());
          }
        }
      }
    }
    assertEquals(List.of(), unsafe);
  }
}
