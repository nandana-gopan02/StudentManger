import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class StudentManager {
    private static final String FILE_NAME ="students.txt";

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        while(true){
            System.out.println("== Student Manager ==");
            System.out.println("1.Add the Student Data");
            System.out.println("2.View Students");
            System.out.println("3.Search Student by Roll Number");
            System.out.println("4.Delete student by Roll Number");
            System.out.println("5.Exit");
            System.out.println("Enter any choice(1-5):");

            int choice=sc.nextInt();
            sc.nextLine(); 

            if(choice==1){
                System.out.println("Enter the Roll no:");
                String roll=sc.nextLine();
                System.out.println("Enter student name:");
                String name=sc.nextLine();
               

                addStudent(name,roll);
            
            }
            else if(choice==2){
                viewStudent();
            }

            else if(choice==3){
                System.out.println("Enter the roll number of the student:");
                String roll=sc.nextLine();
                searchStudent(roll);
            }

            else if(choice==4){
                System.out.println("Enter the roll number of the student to delete:");
                String roll=sc.nextLine();
                deleteStudent(roll);
            }

            else if(choice==5){
                System.out.println("Exit..Good Bye");
                break;
            }
            else{
                System.out.println("Invalid choice!Try again");
            }

        
        }
        sc.close();
    }

    private static void addStudent(String name,String roll){
        try{
            FileWriter writer = new FileWriter(FILE_NAME,true);
            writer.write(roll + "," + name + "\n");
            writer.close();
            System.out.println("Student Successfully added");
        }
        catch ( IOException e){
            System.out.println("Error while adding student:"+ e.getMessage());

        }
    }

    private static void viewStudent(){
        try{
            BufferedReader reader= new BufferedReader(new FileReader(FILE_NAME));
            String line;
            System.out.println("\n==Student list==");
            while((line=reader.readLine()) != null){
                String[] data =line.split(",");
                System.out.println("Roll No:" + data[0] + " Name:" + data[1]);
            }
            reader.close();
        }
        catch(IOException e){
            System.out.println("Error while reading file:"+ e.getMessage());
        }
    }

    private static void searchStudent(String rollToFind){
        try{
            BufferedReader reader=new BufferedReader(new FileReader((FILE_NAME)));
            String line;
            boolean found=false;

            while((line=reader.readLine() )!=null){
                String[] data=line.split(",");
                if (data[0].equals(rollToFind)){
                    System.out.println("Found Item: Name-> "+ data[1] + " Roll no-> "+ data[0] );
                    found=true;
                    break;
                }

            }
            reader.close();
            if(!found){
                System.out.println("Student with roll no" + rollToFind + "not found");

            }

        }
        catch(IOException e){
            System.out.println("Error while searching:"+ e.getMessage());
        }
    }

    private static void deleteStudent( String rollToDelete){
        try{
            File inputFile = new File(FILE_NAME);
            File tempFile = new File("temp.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String line;
            boolean deleted =false;

            while((line=reader.readLine())!= null){
                String[] data=line.split(",");
                if (data[0].equals(rollToDelete)){
                    deleted=true;
                    continue;
                }
                writer.write(line + "\n");
            }

            reader.close();
            writer.close();

            if(inputFile.delete()){
                tempFile.renameTo(inputFile);
            }
            if(deleted){
                System.out.println("Student with Roll No " + rollToDelete + " deleted.");

            }else{
                System.out.println("Student with Roll No" + rollToDelete + "not deleted");
            }
        }
        catch(IOException e){
            System.out.println("Error"+e.getMessage());
        }
    }
    
}
