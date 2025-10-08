package com.amazon.amazon_backend_sample.constants;

import com.amazon.amazon_backend_sample.model.Category;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static com.amazon.amazon_backend_sample.model.Category.*;

public class AmazonConstants {

    public static Set<Category> TAXABLE_CATEGORIES = new HashSet<>(Arrays.asList(FOOD,CLOTHES,ELECTRONIC,BEAUTY,PHARMACY));
    public static Double TAX_PERCENT = 0.08;
    public static Double SHIPPING_CHARGES = 5.0;
}
