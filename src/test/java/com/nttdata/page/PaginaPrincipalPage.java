package com.nttdata.page;

import org.openqa.selenium.By;


import java.util.Map;

public class PaginaPrincipalPage {
    public static final Map <String, By> categoria = Map.of(
            "Clothes", By.xpath("//*[@id='category-3']/a"),
            "Auto", By.xpath("//*[@id='category-x']/a")
    );

    public static By Men = By.id("category-4");

}
