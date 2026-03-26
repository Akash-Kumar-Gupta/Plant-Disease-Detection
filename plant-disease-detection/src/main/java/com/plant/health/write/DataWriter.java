package com.plant.health.write;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.plant.health.model.PlantHealthRecord;

public class DataWriter
{
	public void appendRecord(Path csvPath, PlantHealthRecord record) throws IOException
	{
		ensureDirectory(csvPath);
		boolean fileExists = Files.exists(csvPath);
		
		try(BufferedWriter writer = new BufferedWriter(new FileWriter(csvPath.toFile(), true)))
		{
			if(!fileExists)
			{
				writer.write(String.join(",", PlantHealthRecord.CSV_HEADERS));
				writer.newLine();
			}
			
			writer.write(String.join(",", record.toCsvRow()));
			writer.newLine();
		}
	}
	

	private void ensureDirectory(Path csvPath) throws IOException
	{
		Path parent = csvPath.getParent();
		if(parent != null && !Files.exists(parent))
		{
			Files.createDirectories(parent);
		}
		
		File f = csvPath.toFile();
		if(!f.exists())
		{
			//File is created
		}
	}
}
