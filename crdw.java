package anjalii;
// import java.util.Scanner;
// import java.io.*;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class crdw {

    // CREATE FILE
    void createFile() {
        try {
            File f1 = new File("C:\\Users\\anjal\\OneDrive\\Documents\\File_Handling\\data.txt");
            if (f1.createNewFile()) {
                System.out.println("File created");
            } else {
                System.out.println("File already exists");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ FILE
    void readDataFromFile() {
        try {
            FileReader fr = new FileReader("C:\\Users\\anjal\\OneDrive\\Documents\\File_Handling\\data.txt");
            int data;
            while ((data = fr.read()) != -1) {
                System.out.print((char) data);
            }
            fr.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // DELETE FILE
    void deleteFile() {
        File file = new File("C:\\Users\\anjal\\OneDrive\\Documents\\File_Handling\\data.txt");
        if (file.delete()) {
            System.out.println("File deleted");
        } else {
            System.out.println("File not found");
        }
    }

    // WRITE FILE
    void writeInFile() {
        try {
            FileWriter fw = new FileWriter("C:\\Users\\anjal\\OneDrive\\Documents\\File_Handling\\data.txt");
            fw.write("How are you all guys");
            fw.close();
            System.out.println("Data written successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        crdw obj = new crdw();

        System.out.println("1. Create File");
        System.out.println("2. Read File");
        System.out.println("3. Delete File");
        System.out.println("4. Write File");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();

        switch (num) {
            case 1:
                obj.createFile();
                break;
            case 2:
                obj.readDataFromFile();
                break;
            case 3:
                obj.deleteFile();
                break;
            case 4:
                obj.writeInFile();
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}