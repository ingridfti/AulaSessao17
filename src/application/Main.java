package application;

import entities.Produto;
import services.CalculationService;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Produto> list = new ArrayList<>();

        String path = "/Users/xbrain/atv.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line = br.readLine();
            while (line != null) {
                String[] fields = line.split(",");
                list.add(new Produto(fields[0], Double.parseDouble(fields[1])));
                line = br.readLine();
            }

            Produto x = CalculationService.max(list);
            System.out.println("Max: ");
            System.out.println(x);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}