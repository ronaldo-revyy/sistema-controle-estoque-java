package com.estoque;

import com.estoque.view.MenuPrincipal;
import java.io.PrintStream;

public class App {

    public static void main(String[] args) {

        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (Exception e) {
        }

        new MenuPrincipal().iniciar();
    }
}