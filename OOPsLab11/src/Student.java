import java.io.*;
import java.util.*;

public class Student {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter PF Lab Marks: ");
        int pfLab = sc.nextInt();

        System.out.print("Enter PF Theory Marks: ");
        int pfTheory = sc.nextInt();

        ArrayList<String> courses = new ArrayList<>();



        // Check eligibility for OOP
        if (pfLab >= 50 && pfTheory >= 50) {
            courses.add("OOP Lab");
            courses.add("OOP Theory");
        }

        // Credit hour check (3 per course, max 15)
        if (courses.size() * 3 > 15) {
            System.out.println("Cannot register more than 15 credit hours");
            return;
        }

        String path = "C:\\Users\\hp\\Desktop\\"+name+".txt";

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(path));

            bw.write("The Name is: "+name);
            bw.newLine();
            bw.write("The ID is: " + id);
            bw.newLine();
            bw.write("Courses: ");
            bw.newLine();

            for (String c : courses) {
                bw.write(c);
                bw.newLine();
            }

            bw.close();

            // Read file
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}