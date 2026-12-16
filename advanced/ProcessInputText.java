import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;


public class ProcessInputText {
    public static void main(String[] args) {
        try(var in = new BufferedReader(new FileReader(new File("./input.txt")));
            var out = new BufferedWriter(new FileWriter(new File("./output.txt")))) {
            out.write("class Student{\n");
            String s;
            while((s = in.readLine()) != null) {
                out.write("\tvoid " + s + " (){}\n");
            }
            out.write("}");
        } catch (Exception e) {
        }
    }
    
}
