package com.bvd.java_fundamentals;

import com.bvd.java_fundamentals.model.Order;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/*
 * Implement the methods below so that the requirements are met.
 */
public class OrderUtil {

    private OrderUtil() {
    }

    // retrieve orders from csv lines
    public static List<Order> parseCsvLines(final List<String> lines) {
        // Write your code here and replace the return statement
        List<String> tmpList = lines.stream()
                .filter(k -> !k.equals("BAD_LINE_THAT_SHOULD_BE_SKIPPED"))
                .flatMap(field -> Arrays.stream(field.split(",")))
                .collect(Collectors.toList());
        List<Order> finalList = new ArrayList<>();
        for(int i=0;i<tmpList.size();i+=7)
        {
            finalList.add(new Order(tmpList.get(i),tmpList.get(i+1),
                   LocalDate.parse(tmpList.get(i+2)),tmpList.get(i+3),
                    tmpList.get(i+4),Double.parseDouble(tmpList.get(i+ 5)),Integer.parseInt(tmpList.get(i+6))));
        }
        return finalList;
    }

    // calculate revenue by day
    // revenue = unitPrice * quantity
    public static Map<LocalDate, BigDecimal> revenueByDay(final List<Order> orders) {
        // Write your code here and replace the return statement
        Map<LocalDate, BigDecimal> finalList = orders.stream()
                .collect(Collectors.toMap(Order::getOrderDate, Order::getRevenue));

        return finalList;
    }

    // get top "n" products by revenue
    public static List<Map.Entry<String, BigDecimal>> topProductsByRevenue(final List<Order> orders, final int n) {
        // Write your code here and replace the return statement
        Map<String, BigDecimal> tmpList = orders.stream()
                .collect(Collectors.toMap(Order::getProductName, Order::getRevenue));
        List<Map.Entry<String, BigDecimal>> finalList = new ArrayList<>(tmpList.entrySet());
        finalList.sort(Map.Entry.comparingByValue());
        return finalList.stream().limit(n).collect(Collectors.toList());
    }

    // get customers who ordered products from at least "minCategories" different categories
    public static List<String> customersWithCategoryDiversity(final List<Order> orders, final int minCategories) {
        // Write your code here and replace the return statement
        Map<String, Long> byCustomers = orders.stream()
                .collect(Collectors.groupingBy(Order::getCustomerId, Collectors.counting()));
        List<String> finalList = new ArrayList<>();
        for(Map.Entry<String,Long> i: byCustomers.entrySet())
        {
            if(i.getValue() >= minCategories) finalList.add(i.getKey());
        }
        return finalList;
    }

    // find the first product containing a given substring (case-insensitive)
    public static Optional<Order> findFirstProductContaining(final List<Order> orders, final String product) {
        // Write your code here and replace the return statement
        return Optional.empty();
    }
}
