package com.example.myapplication;

public class Main
{
    public static void Main()
    {
        String productName = "Мышка";
        double productPrice = 2599.99;
        int quantity = 10;
        System.out.println("Вывести с новой строки");
        System.out.print("Вывод сразу к последнему элемениту");

        if (productName.equals("Мышка"))
        {
            System.out.println("Название сошлось");
        }
        else if (quantity == 10)
        {
            System.out.println("Кол-вло товара 10");
        }
    }
}
