package Tools;

import Models.User;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class CsvFileReader {

    public static ArrayList<User> readUsersCsvFile(String filePath) throws FileNotFoundException {

        ArrayList<User> usersArray = new ArrayList<User>();

        File usersFile = new File(filePath);
        Scanner fileScanner = new Scanner(usersFile);

        // Avançar o cabeçalho
        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();
            String[] separatedLine = line.split(";");

            String newUserType = separatedLine[0];
            String newUsername = separatedLine[1];
            String newUserPassword = separatedLine[2];

            User newUser = new User(newUserType,newUsername,newUserPassword);
            usersArray.add(newUser);

        }

        return usersArray;
    }

}