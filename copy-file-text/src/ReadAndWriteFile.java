import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.FileAlreadyExistsException;


public class ReadAndWriteFile {


    public void readFile (String sourceFile, String targetFile) {
       try {
           File fileSource = new File(sourceFile);
           File fileTarget = new File(targetFile);
           if (!fileSource.exists()) {
               throw new FileNotFoundException();
           }
           if (fileTarget.exists()) {
               throw new FileAlreadyExistsException("File đã tồn tại");
           }

           FileReader fileReader = new FileReader(fileSource);
           FileWriter fileWriter = new FileWriter(fileTarget);
           int character;
           int count = 0;
           while ((character = fileReader.read()) != -1) {
               fileWriter.write(character);
               count++;
           }
           fileReader.close();
           fileWriter.close();
           System.out.println("Đã copy: " + count + " ký tự.");

       } catch (Exception e) {
           System.out.println("File không tồn tại or nội dung có lỗi");
       }
    }


}
