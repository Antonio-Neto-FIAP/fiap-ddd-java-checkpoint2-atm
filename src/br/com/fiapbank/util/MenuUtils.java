package br.com.fiapbank.util;

import java.io.IOException;

public class MenuUtils {
    public static void limparTerminal() {
        String os = System.getProperty("os.name").toLowerCase();

        try {
            if (os.contains("win")) {
                // Windows
                new ProcessBuilder("cmd", "/c", "cls")
                        .inheritIO()
                        .start()
                        .waitFor();
            } else {
                // Linux e Mac
                new ProcessBuilder("clear")
                        .inheritIO()
                        .start()
                        .waitFor();
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Não foi possível limpar o terminal.");
        }
    }

    public static void limparTerminal(Integer delay) {
        String os = System.getProperty("os.name").toLowerCase();

        try {
            Thread.sleep(delay);
            if (os.contains("win")) {
                // Windows
                new ProcessBuilder("cmd", "/c", "cls")
                        .inheritIO()
                        .start()
                        .waitFor();
            } else {
                // Linux e Mac
                new ProcessBuilder("clear")
                        .inheritIO()
                        .start()
                        .waitFor();
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Não foi possível limpar o terminal.");
        }
    }
}
