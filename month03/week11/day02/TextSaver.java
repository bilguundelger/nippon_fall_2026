import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class TextSaver {
    public boolean saveText(String filePath, String content){
        if (filePath == null || content == null){
            return false;
        }
        try(FileWriter fw = new FileWriter(filePath)){
            fw.write(content);
            return true;
        }catch (IOException e){
            return false;
        }
        

    }
    
}