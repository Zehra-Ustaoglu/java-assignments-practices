package com.example.sales;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {
        InputStream is = Main.class.getResourceAsStream("/salesdata.csv");
        if (is == null) {
            System.err.println("CSV is not found!");
            return;
        }

        try (Stream<String> lines =
                     new BufferedReader(new InputStreamReader(is)).lines()) {

            List<Sale> sales = lines
                    .skip(1)
                    .map(Sale::fromCsv)
                    .collect(Collectors.toList());

            System.out.println("total line number " + sales.size());
            System.out.println("first record:");
            System.out.println(sales.get(0));

            System.out.println("\n=== 2) Electronics & Amount > 200 Filter & Sort ===");
            filterAndSortElectronics(sales);

            System.out.println("\n=== 3) Total and Average Amount ===");
            aggregateTotals(sales);

            System.out.println("\n=== 4) Grouping by City (Number) ===");
            groupByCity(sales);

            System.out.println("\n=== 5) Highest Sales by Region ===");
            topSalePerRegion(sales);

        }
    }

    private static void filterAndSortElectronics(List<Sale> sales) {
        sales.stream()
                .filter(s -> s.getCategory().equalsIgnoreCase("Electronics"))
                .filter(s -> s.getAmount() > 200)
                .sorted((s1, s2) -> Double.compare(s2.getAmount(), s1.getAmount())) // desc
                .forEach(System.out::println);
    }

    private static void aggregateTotals(List<Sale> sales) {
        double totalRevenue = sales.stream()
                .mapToDouble(Sale::getAmount)
                .sum();

        double averageAmount = sales.stream()
                .mapToDouble(Sale::getAmount)
                .average()
                .orElse(0.0);

        System.out.println("Total Revenue: " + totalRevenue);
        System.out.println("Average Sale Amount: " + averageAmount);
    }

    private static void groupByCity(List<Sale> sales) {
        sales.stream()
                .collect(Collectors.groupingBy(
                        Sale::getCity,
                        Collectors.counting()
                ))
                .forEach((city, count) ->
                        System.out.println(city + " -> " + count + " transaction(s)")
                );
    }

    private static void topSalePerRegion(List<Sale> sales) {
        sales.stream()
                .collect(Collectors.groupingBy(
                        Sale::getRegion,
                        Collectors.maxBy((s1, s2) ->
                                Double.compare(s1.getAmount(), s2.getAmount()))
                ))
                .forEach((region, maxSaleOpt) -> maxSaleOpt.ifPresent(
                        sale -> System.out.println(region + " -> " + sale)
                ));
    }
}
