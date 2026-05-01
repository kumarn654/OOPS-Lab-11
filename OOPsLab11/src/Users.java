import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;


public class Users {
    int element;  // just insert number

    public Users(int element) {
        this.element = element;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Users> user = new ArrayList<>();

        // lets create the file
        File file = new File("C:\\Users\\hp\\Desktop\\Desktop.txt");
        // lets add the element inside the array list by user

        for(int i=0;i<5;i++){
            System.out.print("Enter the Element "+(i+1)+" is:");
            int element = sc.nextInt();
            user.add(new Users(element));
        }

        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\hp\\Desktop\\Desktop.txt"));

            for(Users u : user){
                bw.write("Element : "+u.element);
                bw.newLine();

            }
            bw.close();

        }catch (Exception e){
            System.out.println("Error :"+e.getMessage());
        }

        // read the file

        try {
            FileReader fileReader = new FileReader("C:\\Users\\hp\\Desktop\\Desktop.txt");
            BufferedReader br = new BufferedReader(fileReader);

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);

            }
            br.close();
        }
            catch(Exception e) {
            System.out.println("File not Found");
        }

        // delete the file
        if(file.delete()){  // boolean if true so print the message
            System.out.println("File deleted");
        }
        else {
            System.out.println("File is not Deleted");
        }

    }
}
