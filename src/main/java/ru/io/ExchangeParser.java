package ru.io;

import ru.exceptions.InvalidDataException;
import ru.model.Bank;
import ru.model.ExchangeQuote;
import ru.model.ExchangeRate;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static ru.util.DateFormats.DF;

public class ExchangeParser {
    public Scanner takeDataFromScanner(String fileName) throws IOException {
        Scanner scanner = new Scanner(new File(fileName));

        return scanner;
    }

    public List<ExchangeRate> parseExchangeRatesFromData(Scanner scanner) throws IOException {
        List<String> bad = new ArrayList<>();
        List<ExchangeRate> out = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                continue;
            }

            try {
                String[] parts = line.split("\\s+");
                LineValidator.requireParts(parts, 4, line);
                ExchangeRate rate = new ExchangeRate(
                        parts[0],
                        parts[1],
                        Double.parseDouble(parts[2]),
                        LocalDate.parse(parts[3], DF)
                );
                out.add(rate);
            } catch (Exception e) {
                bad.add(line + " -> " + e.getMessage());
            }
        }

        if (!bad.isEmpty()) {
            throw new InvalidDataException("Ошибки в файле курсов:\n" + String.join("\n", bad));
        }
        return out;
    }

    public List<Bank> parseBanksFromData(Scanner scanner) throws IOException {
        List<Bank> out = new ArrayList<>();
        List<String> bad = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                continue;
            }

            try {
                String[] parts = line.split("\\s+");
                LineValidator.requireParts(parts, 2, line);
                out.add(new Bank(parts[0], Long.parseLong(parts[1])));
            } catch (Exception e) {
                bad.add(line + " -> " + e.getMessage());
            }
        }

        if (!bad.isEmpty()) {
            throw new InvalidDataException("Ошибки в файле банков:\n" + String.join("\n", bad));
        }
        return out;
    }

    public List<ExchangeQuote> parseQuotesFromData(Scanner scanner) throws IOException {
        List<String> bad = new ArrayList<>();
        List<ExchangeQuote> out = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                continue;
            }

            try {
                String[] parts = line.split("\\s+");
                LineValidator.requireParts(parts, 5, line);

                out.add(new ExchangeQuote(
                        parts[0],
                        parts[1],
                        Double.parseDouble(parts[2]),
                        LocalDate.parse(parts[3], DF),
                        Double.parseDouble(parts[4])
                ));
            } catch (Exception e) {
                bad.add(line + " -> " + e.getMessage());
            }
        }

        if (!bad.isEmpty()) {
            throw new InvalidDataException("Ошибки в файле котировок:\n" + String.join("\n", bad));
        }
        return out;
    }
}
