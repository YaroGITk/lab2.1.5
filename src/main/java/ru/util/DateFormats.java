package ru.util;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class DateFormats {
  public static final DateTimeFormatter DF = DateTimeFormatter.ofPattern("yyyy.MM.dd", Locale.US);
  private DateFormats() {}
}
