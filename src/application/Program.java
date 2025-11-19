package application;

import java.io.*;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        String path = "C:\\Users\\sinni\\OneDrive\\Documentos\\Java archives\\in.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line = br.readLine();

            while (line != null) {
                System.out.println(line);
                line = br.readLine();
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
