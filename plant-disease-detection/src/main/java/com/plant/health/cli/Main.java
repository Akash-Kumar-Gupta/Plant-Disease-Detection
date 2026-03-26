package com.plant.health.cli;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

import com.plant.health.analysis.ParameterAnalysis;
import com.plant.health.model.PlantHealthRecord;
import com.plant.health.read.DataReader;
import com.plant.health.summary.SummaryGenerator;
import com.plant.health.write.DataWriter;

public class Main 
{
	private static final Path CSV_PATH = Path.of("data", "plant_health_records.csv");
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		DataWriter writer = new DataWriter();
		DataReader reader = new DataReader();
		
		System.out.println("..... Plant Disease Detection .....");
		
		boolean run = true;
		while(run)
		{
			PrintMenu();
			String choice = sc.nextLine().trim();
			
			switch(choice)
			{
			    case "1" : addRecordFlow(sc, writer);
			               break;
			
			    case "2" : showAllRecords(reader);
			               break;
			               
			    case "3" : showPlantAnalysis(reader, 0);
			    	       break;
			    	       
			    case "4" : showPlantAnalysis(reader, 1);
	    	               break;
			
			    case "5" : 
				         {
					         run = false;
					         System.out.println("Exiting system.");
					         System.out.println("Have a Good Day");
					         break;
					     }
				
			    default : System.out.println("Invalid option...");
			}
		}
		
		sc.close();
	}

	private static void PrintMenu() 
	{
		System.out.println("...Menu...");
		System.out.println("(1) Add plant sensor data.");
		System.out.println("(2) Show all records.");
		System.out.println("(3) Show the Plant data analysis.");
		System.out.println("(4) Show the Plant data analysis summary.");
		System.out.println("(5) Exit");
		System.out.println("Choose an option : ");
	}
	
	private static void addRecordFlow(Scanner sc, DataWriter writer)
	{
		try
		{
			String plantId = prompt(sc, "Plant Id [P-101] : ");
			double leafMoistureContent = promptDouble(sc, "Leaf MOisture[%] [0-100]: ", 0, 100);
			double soilPh = promptDouble(sc, "Soil pH [0-14] : ", 0, 14);
			double temperature = promptDouble(sc, "Temperature(C) : ", -100, 1000);
			double humidity = promptDouble(sc, "Humidity(%) [0-100] : ", 0, 100);
			double leafColorIndex = promptDouble(sc, "Leaf Color Index [-1000 - 100000] : ", -1000, 100000);
			
			PlantHealthRecord rec = new PlantHealthRecord(plantId, LocalDateTime.now(), leafMoistureContent, soilPh, temperature, humidity, leafColorIndex);
			DataWriter dt=new DataWriter();
			dt.appendRecord(CSV_PATH, rec);
			
		}
		

		catch(IllegalArgumentException iae)
		{
			System.err.print("Invalid input : " + iae.getMessage());
		} 

		catch(IOException io)
		{
			System.err.println("Failed to write record : " + io.getMessage());
		}
		
	}

	private static void showAllRecords(DataReader reader) 
	{
		try
		{
			List<PlantHealthRecord> records = reader.readAll(CSV_PATH);
			if(records.isEmpty())
			{
				System.out.println("No record found. Add some data first.");
				return;
			}
			
			System.out.print("----- Records  :  (" + records.size() + ") -----\n");
			records.forEach(r -> System.out.println(r.toString()));
		}
		
		catch(IOException io)
		{
			System.err.print("Failed to read records : " + io.getMessage());
		}
	}
	
	private static String prompt(Scanner sc, String label) 
	{
		System.out.print(label);
		return sc.nextLine().trim();
	}
	
	private static double promptDouble(Scanner sc, String label, double min, double max)
	{
		while(true)
		{
			System.out.print(label);
			String input = sc.nextLine().trim();
			
			try
			{
				double value = Double.parseDouble(input);
				if(value < min || value > max)
				{
					System.out.println("Value must be in [" + min + ", " + max + "]. Try again.");
					continue;
				}
				return value;
			}
			
			catch(NumberFormatException nfe)
			{
				System.out.println("Please enter a valid number. Try again.");
			}
		}
	}
	
	private static void showPlantAnalysis(DataReader reader, int t) 
	{
		try
		{
			List<PlantHealthRecord> records = reader.readAll(CSV_PATH);
			if(records.isEmpty())
			{
				System.out.println("No record found. Add some data first.");
				return;
			}
			
			List<ParameterAnalysis.AnalysisResult> ar = ParameterAnalysis.analyzeAll(records);
			if(t == 0)
			{
				System.out.print("----- Analyzed Records -----\n");
				ar.forEach(r -> System.out.println(r.toString()));
			}
			
			else
			{
				System.out.print("----- Summary -----\n");
				SummaryGenerator.printSummary(ar);
			}
		}
		
		catch(IOException io)
		{
			System.err.print("Failed to read records : " + io.getMessage());
		}
	}
}
