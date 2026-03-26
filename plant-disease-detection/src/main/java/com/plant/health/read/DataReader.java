package com.plant.health.read;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import com.plant.health.model.PlantHealthRecord;

public class DataReader 
{
    public List<PlantHealthRecord> readAll(Path csvPath) throws IOException
    {
        List<PlantHealthRecord> result = new ArrayList<>();
        if (!Files.exists(csvPath))
        {
            return result;
        }

        List<String> lines = Files.readAllLines(csvPath);
        if (lines.isEmpty()) return result;

        for (int i = 1; i < lines.size(); i++) 
        {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;

            String[] tokens = line.split(",", -1);
            if (tokens.length < PlantHealthRecord.CSV_HEADERS.length)
            {
                continue;
            }
            
            try 
            {
               
                String plantId = tokens[0];
                LocalDateTime ts = LocalDateTime.parse(tokens[1]);
                double leafMoisture = Double.parseDouble(tokens[2]);
                double soilPh = Double.parseDouble(tokens[3]);
                double tempC = Double.parseDouble(tokens[4]);
                double humidity = Double.parseDouble(tokens[5]);
                double lci = Double.parseDouble(tokens[6]);

                PlantHealthRecord rec = new PlantHealthRecord(plantId, ts, leafMoisture, soilPh, tempC, humidity, lci);
                result.add(rec);
            } 
            
            catch (DateTimeParseException | IllegalArgumentException e)
            {
            	System.out.println(e.getMessage());
            }
        }
        return result;
    }

}
