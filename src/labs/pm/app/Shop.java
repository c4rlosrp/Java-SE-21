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
import java.util.stream.Stream;

import static java.util.Locale.filter;

/**
 * {@code Shop} class represents am aplication that ,anages Products
 * @version 4.0
 * @author oracle
 **/
public class Shop {

    public static void main(String[] args) {

        try {
            ProductManager pm = new ProductManager("es-ES");
//            System.setProperty("java.locale.providers", "HOST,CLDR");

            //Product p1 = pm.createProduct(101, "Tea", BigDecimal.valueOf(1.99), Rating.NOT_RATED);

            //pm.parseProduct("D,101,Tea,1.99,0,25/11/26");


//            pm.printProductReport(101);
//            pm.parseReview("101,4,Nice hot cup of tea");
//            //pm.parseReview("Despues de esto nos vamos para casa");
//            pm.parseReview("101,1,Meh");
//            pm.parseReview("101,1,No esta tan bueno");
//            pm.parseReview("101,5,Is the best hot cup of tea i drink in all my life");
//            pm.parseReview("101,3,Not bad");
//            pm.parseReview("101,4,Really good");

//        p1 = pm.reviewProduct(101, Rating.FOUR_STAR, "Nice hot cup of tea");
//        p1 = pm.reviewProduct(p1, Rating.ONE_STAR, "Meh");
//        p1 = pm.reviewProduct(p1, Rating.ONE_STAR, "No esta tan bueno");
//        p1 = pm.reviewProduct(p1, Rating.FIVE_STAR, "Is the best hot cup of tea i drink in all my life");
//        p1 = pm.reviewProduct(p1, Rating.THREE_STAR, "Not bad");
//        p1 = pm.reviewProduct(p1, Rating.FOUR_STAR, "Really good");
            pm.printProductReport(101);

//            pm.parseProduct("D,102,Coffee,1.99,0,25/11/26");
//
//
//            pm.parseReview("102,3,Coffee was ok");
//            pm.parseReview("102,1,Where is the milk?!");
//            pm.parseReview("102,5,It's perfect with ten spoons of sugar!");
//
            pm.printProductReport(102);
//
//            pm.parseProduct("F,103,Cake,3.99,0,25/11/26");
//
//            pm.parseReview("103,5,Very nice cake");
//            pm.parseReview("103,4,Good, but I've expected more chocolate");
//            pm.parseReview("103,5,This cake is perfect!");


            pm.printProductReport(103);



//
//        Product p2 = pm.createProduct(102, "Coffee",
//                BigDecimal.valueOf(1.99), Rating.NOT_RATED);
//        p2 = pm.reviewProduct(p2, Rating.THREE_STAR, "Coffee was ok");
//        p2 = pm.reviewProduct(p2, Rating.ONE_STAR, "Where is the milk?!");
//        p2 = pm.reviewProduct(p2, Rating.FIVE_STAR,
//                "It's perfect with ten spoons of sugar!");
//        pm.printProductReport(p2);
//
//        Product p3 = pm.createProduct(103, "Cake",
//                BigDecimal.valueOf(3.99), Rating.NOT_RATED,
//                LocalDate.now().plusDays(0));
//        p3 = pm.reviewProduct(p3, Rating.FIVE_STAR, "Very nice cake");
//        p3 = pm.reviewProduct(p3, Rating.FOUR_STAR,
//                "Good, but I've expected more chocolate");
//        p3 = pm.reviewProduct(p3, Rating.FIVE_STAR, "This cake is perfect!");
//        pm.printProductReport(p3);
//
//        Product p4 = pm.createProduct(104, "Cookie",
//                BigDecimal.valueOf(2.99), Rating.NOT_RATED,
//                LocalDate.now());
//        p4 = pm.reviewProduct(p4, Rating.THREE_STAR, "Just another cookie");
//        p4 = pm.reviewProduct(p4, Rating.THREE_STAR, "Ok");
        pm.printProductReport(104);
//
//        Product p5 = pm.createProduct(105, "Hot Chocolate",
//                BigDecimal.valueOf(2.50), Rating.NOT_RATED);
//        p5 = pm.reviewProduct(p5, Rating.FOUR_STAR, "Tasty!");
//        p5 = pm.reviewProduct(p5, Rating.FOUR_STAR, "No bad at all");
        pm.printProductReport(105);
//
//        Product p6 = pm.createProduct(106, "Chocolate",
//                BigDecimal.valueOf(2.50), Rating.NOT_RATED,
//                LocalDate.now().plusDays(0));
//        p6 = pm.reviewProduct(p6, Rating.TWO_STAR, "Too sweet");
//        p6 = pm.reviewProduct(p6, Rating.THREE_STAR, "Better then cookie");
//        p6 = pm.reviewProduct(p6, Rating.TWO_STAR, "Too bitter");
//        p6 = pm.reviewProduct(p6, Rating.ONE_STAR, "I don't get it!");
        pm.printProductReport(106);

//        for (Product p: pm.products.keySet()){
//            System.out.println("Reseñas de " + p);
//            for (Review r : pm.products.get(p)){
//                System.out.println("\t" + r);
//            }
//
//        }

        pm.createProduct(164, "Kombucha", BigDecimal.valueOf(1.99), Rating.NOT_RATED);
        pm.reviewProduct(164, Rating.TWO_STAR, "Looks like tea but is it?");
        pm.reviewProduct(164, Rating.FOUR_STAR, "Fine tea");
        pm.reviewProduct(164, Rating.ONE_STAR, "This is not tea");
        pm.reviewProduct(164, Rating.FIVE_STAR, "Perfect!");
        pm.printProductReport(164);


        pm.dumpData();
        pm.restoreData();


        pm.printProducts(p -> p.getPrice().floatValue() < 2,
                (p1, p2) ->
                        p2.getRating().ordinal() - p1.getRating().ordinal()
        );


//        pm.printProducts((pr1,pr2)-> pr1.getRating().ordinal() - pr2.getRating().ordinal());

//        Comparator<Product> priceSorter = (pr1,pr2) -> pr2.getPrice().compareTo(pr1.getPrice());
//        Comparator<Product> ratingSorter = (pr1,pr2)-> pr1.getRating().ordinal() - pr2.getRating().ordinal();
//        pm.printProducts(p -> p.getPrice().floatValue() < 3,
//                priceSorter);
//        pm.printProducts(p -> p.getPrice().floatValue() < 4,
//                priceSorter.thenComparing(ratingSorter).reversed());
//
//
//        pm.getDiscounts().forEach( (k,v) -> System.out.println(k + "\t" + v));
        } catch (ProductManagerException e) {
            Throwable cause = e.getCause();
        }
    }

}