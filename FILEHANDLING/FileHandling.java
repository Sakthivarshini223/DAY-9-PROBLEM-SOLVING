import java.io.*;
public class FileHandling{
 public static void main(String args[]){
    try{
    BufferedReader bf=new BufferedReader(new FileReader("input.txt"));
    String line;
    while((line=bf.readLine())!=null){
        System.out.print(line);

    }
    bf.close();
    }
    catch(IOException e){
        System.out.println("An error occurred while reading the file:"+e.getMessage());
    }
 }
}