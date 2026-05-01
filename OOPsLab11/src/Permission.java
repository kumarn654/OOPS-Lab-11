
import java.io.File;
import java.util.Scanner;
public class Permission {
    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            File file = new File("C:\\Users\\hp\\Desktop\\Confidential.txt");

            try {
                file.createNewFile();
            } catch (Exception e) {
                System.out.println("Error!");
            }

            System.out.print("Enter Designation: ");
            String role = sc.nextLine();

            if (role.equalsIgnoreCase("Faculty")) {
                file.setReadable(true);
                file.setWritable(true);
                file.setExecutable(true);
            } else if (role.equalsIgnoreCase("Student")) {
                file.setReadable(true);
                file.setWritable(false);
                file.setExecutable(false);
            }


            System.out.println("Readable Permission: "+ file.canRead());
            System.out.println("Writable Permission: "+ file.canWrite());
            System.out.println("Executable Permission: "+ file.canExecute());
        }
    }

