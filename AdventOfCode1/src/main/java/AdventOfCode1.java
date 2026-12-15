/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main.java;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author info
 */
public class AdventOfCode1 {
    private static final Map<Integer, Integer> occurranceMap = new HashMap<>();

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
        processInput();
        
        long result = 0;
        var iterator = occurranceMap.entrySet().stream()
            .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
            .map(Map.Entry::getKey)
            .iterator();
        for (int i = 0; i < 3; i++) {   
            int occurrance = iterator.next();
            if (i == 0) {
                result = occurrance;
            } else {
                result *= occurrance;
            }
            
            System.out.println(occurrance);
        }
        
        System.out.println(result);
    }

    private static void processLine(String line) {
        int product = Integer.parseInt(line);
        
        if (!occurranceMap.containsKey(product)) {
            occurranceMap.put(product, 1);
            return;
        }
        
        int count = occurranceMap.get(product);
        occurranceMap.put(product, count + 1);
    }
    
    private static void processInput() throws IOException {
        ClassLoader classloader = Thread.currentThread().getContextClassLoader();
        InputStream inputStream = classloader.getResourceAsStream("main/resources/input.txt");
        InputStreamReader streamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
        BufferedReader reader = new BufferedReader(streamReader);
        for (String line; (line = reader.readLine()) != null;) {
            processLine(line);
        }
    }
}
