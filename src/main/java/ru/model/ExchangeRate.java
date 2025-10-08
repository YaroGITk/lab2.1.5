package ru.model;

import java.time.LocalDate;
import java.util.Objects;

public class ExchangeRate extends Item {
  private final CurrencyPair pair;
  private final double rate;
  private final LocalDate date;

  public ExchangeRate(String currency1, String currency2, double rate, LocalDate date) {
    this(new CurrencyPair(currency1, currency2), rate, date);
  }

  public ExchangeRate(CurrencyPair pair, double rate, LocalDate date) {
    if (rate <= 0) throw new IllegalArgumentException("Курс должен быть > 0");
    this.pair = Objects.requireNonNull(pair, "pair");
    this.rate = rate;
    this.date = Objects.requireNonNull(date, "date");
  }

  public CurrencyPair getPair() { return pair; }
  public String getCurrency1() { return pair.base(); }
  public String getCurrency2() { return pair.quote(); }
  public double getRate() { return rate; }
  public LocalDate getDate() { return date; }

  @Override public int hashCode() { return Objects.hash(pair, rate, date); }
  @Override public String toString() { return date + ": курс " + pair + " = " + rate; }
}

