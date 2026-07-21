/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentinformationsystem;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Ace Z Gutierrez
 */
public class FileManager {

    private static final String FILE_NAME =
            "students.txt";

    public static void saveToFile(
            ArrayList<Student> students) {

        try(
                BufferedWriter writer =
                        new BufferedWriter(
                                new FileWriter(FILE_NAME))
        ) {

            for(Student s : students) {

                writer.write(s.toString());
                writer.newLine();
            }

            System.out.println("Data saved successfully.");

        } catch(IOException e) {

            System.out.println(
                    "Error saving file.");
        }
    }

    public static ArrayList<Student> loadFromFile() {

        ArrayList<Student> list = new ArrayList<>();

        try {

            File file = new File(FILE_NAME);

            if(!file.exists())
                return list;

            Scanner sc =
                    new Scanner(file);

            while(sc.hasNextLine()) {

                String line =
                        sc.nextLine();

                String[] data =
                        line.split(",");

                int id =
                        Integer.parseInt(data[0]);

                String name =
                        data[1];

                String course =
                        data[2];

                int age =
                        Integer.parseInt(data[3]);

                list.add(
                        new Student(
                                id,
                                name,
                                course,
                                age
                        )
                );
            }

            sc.close();

        } catch(Exception e) {

            System.out.println(
                    "Error loading file.");
        }

        return list;
    }
}

