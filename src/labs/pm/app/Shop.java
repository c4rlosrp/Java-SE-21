/*
 * Copyright (c) 2026.
 * This program is free software: you can redistribute it and/or modify it under the terms of the GNU General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU General Public License for more details.
 * You should have received a copy of the GNU General Public License along with this program.  If not, see http://www.gnu.org/licenses/.
 */

package labs.pm.app;

import labs.pm.data.*;

import javax.swing.plaf.basic.BasicRadioButtonMenuItemUI;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.Stream;


import static java.util.Locale.filter;

/**
 * {@code Shop} class represents am aplication that ,anages Products
 *
 * @author oracle
 * @version 4.0
 **/
public class Shop {

    public static void main(String[] args) {

        try {
            AtomicInteger clientCount = new AtomicInteger(0);

            ProductManager pm = ProductManager.getInstance();

            Callable<String> client = () -> {

                String clientId = "Cliente " + clientCount.incrementAndGet();
                String threadName = Thread.currentThread().getName();

                int productId = ThreadLocalRandom.current().nextInt(9) + 101;

                String languageTag = ProductManager.getSupporterLocales()
                        .stream()
                        .skip(ThreadLocalRandom.current().nextInt(5))
                        .findFirst().get();
                StringBuilder log = new StringBuilder();
                log.append(clientId + " " + threadName + "\n-\tstart of log\t-\n");

                log.append(pm.getDiscounts(languageTag)
                        .entrySet()
                        .stream()
                        .map(entry -> entry.getKey() + "\t" + entry.getValue())
                        .collect(Collectors.joining("\n"))
                );

                Product product = pm.reviewProduct(productId,
                        Rateable.convert(ThreadLocalRandom.current().nextInt(6))
                        , "Yet another review");

                log.append((product != null) ? "\nProduct " + productId + " reviewed\n" :
                        "\nProduct " + productId + " not reviewed\n");

                pm.printProductReport(productId, languageTag, clientId);

                log.append(clientId + " generated report for " + productId + " product");

                log.append("\n-\tend of log\t-\n");


                return log.toString();
            };

            List<Callable<String>> clients = Stream.generate(()->client)
                                                   .limit(5)
                                                   .collect(Collectors.toList());

            ExecutorService executorService = Executors.newFixedThreadPool(3);


            List<Future<String>> results = executorService.invokeAll(clients);

            executorService.shutdown();

            results.stream().forEach(result -> {
                try {
                    System.out.println(result.get());
                } catch (InterruptedException | ExecutionException e) {
                    Logger.getLogger(Shop.class.getName()).log(Level.SEVERE,
                            "Error retrieving client log " + e);
                }
            });


        } catch (ProductManagerException e) {
            Logger.getLogger(Shop.class.getName()).log(Level.WARNING,
                    "Error en el formato de producto " + e);
        }catch (InterruptedException e) {
            Logger.getLogger(Shop.class.getName()).log(Level.SEVERE,
                    "Error invoking clients " + e);
        }
    }

}