package ru.app;

import ru.model.ExchangeRate;
import ru.exceptions.InvalidDataException;
import ru.io.ExchangeParser;
import ru.model.Item;
import ru.repository.implement.InMemoryExchangeRepository;
import ru.service.ExchangeRateService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    ExchangeParser parser = new ExchangeParser();
    InMemoryExchangeRepository repository = new InMemoryExchangeRepository();
    ExchangeRateService rateService = new ExchangeRateService(repository);
    Scanner scanner = new Scanner("test1.txt");

    try {
      List<Item> exchangeItems = new java.util.ArrayList<>();
      exchangeItems.addAll(parser.parseBanksFromData(parser.takeDataFromScanner("banks.txt")));
      exchangeItems.addAll(parser.parseExchangeRatesFromData(parser.takeDataFromScanner("test1.txt")));
      exchangeItems.addAll(parser.parseQuotesFromData(parser.takeDataFromScanner("quotes.txt")));

      exchangeItems.stream()
              .filter(ExchangeRate.class::isInstance)
              .map(ExchangeRate.class::cast)
              .forEach(repository::add);

      new ConsoleMenu(rateService).loop();
    } catch (InvalidDataException e) {
      System.out.println(e.getMessage());
    } catch (IOException e) {
      System.out.println("Ошибка чтения файлов: " + e.getMessage());
    }
  }
}
