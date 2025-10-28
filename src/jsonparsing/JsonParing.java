package jsonparsing;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonParing {
    public static void main(String[] args) throws FileNotFoundException {

//        FileReader reader=new FileReader("\\Jsonoject\\string.json");
//
//        JsonObject jsonparing=new JSONParser();
//
//        jsonparing.

        String content = new String(Files.readAllBytes(Paths.get("string.json")));

        // Parse to JSONObject
        JSONObject jsonObject = new JSONObject(content);

        // Read fields
        String firstname = jsonObject.string("firstname"));
        String lastname = jsonObject.;



    }
}
