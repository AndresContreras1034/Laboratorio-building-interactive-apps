package com.edu.beeradivser;

import java.util.ArrayList;
import java.util.List;

public class BeerExpert {

    public List<String> getBrands(String beerType) {

        List<String> brands = new ArrayList<>();

        if (beerType.equals("light")) {
            brands.add("Jail Pale Ale");
            brands.add("Gout Stout");
        } else if (beerType.equals("amber")) {
            brands.add("Jack Amber");
            brands.add("Red Moose");
        } else if (beerType.equals("brown")) {
            brands.add("Brown Bear");
            brands.add("Dark Tiger");
        } else if (beerType.equals("dark")) {
            brands.add("Gout Stout");
            brands.add("Dark Panther");
        }

        return brands;
    }
}