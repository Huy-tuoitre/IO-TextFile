import java.io.*;

public class ReadAndWriteFile {
    public void readFile(String filePath ) {
        try {
            File file = new File(filePath);

            if (!file.exists()) {
                throw new FileNotFoundException();
            }

            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));

            String line ="";
            while ((line = bufferedReader.readLine()) != null) {
                String[] listCountries = line.split(",");
                System.out.println("Quốc gia: " + listCountries[2] + " Mã: " + listCountries[1] + " ID: " + listCountries[0]);
            }
        } catch (Exception e) {
            System.out.println("Error");
        }

    }
}