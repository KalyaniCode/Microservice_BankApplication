package com.kalyanicodes.accounts.controller;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.net.URL;
import java.util.*;

public class test2 {
    public static void printUnicodeGrid(String urlString) {
        try {
            Document doc = Jsoup.parse(new URL(urlString), 5000);
            String text = doc.body().text();

            // Split text into lines
            String[] lines = text.split("\\s+");

            List<Integer> xList = new ArrayList<>();
            List<Integer> yList = new ArrayList<>();
            List<Character> charList = new ArrayList<>();


            for (int i = 0; i + 2 < lines.length; i += 3) {
                try {
                    int x = Integer.parseInt(lines[i]);
                    char c = lines[i + 1].charAt(0);
                    int y = Integer.parseInt(lines[i + 2]);

                    xList.add(x);
                    yList.add(y);
                    charList.add(c);
                } catch (NumberFormatException e) {

                }
            }

            if (xList.isEmpty()) {
                System.out.println("No valid grid data found.");
                return;
            }


            int maxX = Collections.max(xList);
            int maxY = Collections.max(yList);


            char[][] grid = new char[maxY + 1][maxX + 1];
            for (int i = 0; i <= maxY; i++) Arrays.fill(grid[i], ' ');


            for (int i = 0; i < xList.size(); i++) {
                grid[yList.get(i)][xList.get(i)] = charList.get(i);
            }


            for (char[] row : grid) {
                System.out.println(new String(row));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        String url = "";//https://docs.google.com/document/d/e/2PACX-1vRPzbNQcx5UriHSbZ-9vmsTow_R6RRe7eyAU60xIF9Dlz-vaHiHNO2TKgDi7jy4ZpTpNqM7EvEcfr_p/pub";
        printUnicodeGrid(url);
    }
}
