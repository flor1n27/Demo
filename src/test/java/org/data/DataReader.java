package org.data;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.Map;

public class DataReader {


    public void getJsonDataToMap(){

                ObjectMapper mapper = new ObjectMapper();

                try {
                    // Read JSON file into a Map
                    Map data = mapper.readValue(new File("data.json"), Map.class);

                    System.out.println(data);
                    System.out.println(data.get("org/data/PurchaseOrder.json")); // Access a value
                } catch (IOException e) {
                    e.printStackTrace();
                }

    }
}
