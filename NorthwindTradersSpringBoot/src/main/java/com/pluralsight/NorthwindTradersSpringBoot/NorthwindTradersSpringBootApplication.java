package com.pluralsight.NorthwindTradersSpringBoot;

import com.pluralsight.NorthwindTradersSpringBoot.userinterface.ConsoleHelper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NorthwindTradersSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(NorthwindTradersSpringBootApplication.class, args);
        String prompt = """
				Please make a choice:
				1. List Products
				2. Add Product
				Choose a number""";

        while(true){
            int choice = ConsoleHelper.promptForInt(prompt);
            switch(choice){
                case 1:
                    doListProducts();
                    break;
                case 2:
                    doAddProduct();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid value please try again!");

            }
        }


    }

    private static void doAddProduct() {
    }

    private static void doListProducts() {
    }




}
