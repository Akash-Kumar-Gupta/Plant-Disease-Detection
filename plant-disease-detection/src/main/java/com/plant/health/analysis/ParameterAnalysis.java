package com.plant.health.analysis;

import java.util.ArrayList;
import java.util.List;

import com.plant.health.model.PlantHealthRecord;

public class ParameterAnalysis
{
	private static final double LEAF_MOISTURE_CONTENT_LOW = 30.0;
	private static final double LEAF_MOISTURE_CONTENT_HIGH = 60.0;
	
	private static final double SOIL_PH_LOW = 5.5;
	private static final double SOIL_PH_HIGH = 7.0;
	
	private static final double TEMPERATURE_LOW = 18.0;
	private static final double TEMPERATURE_HIGH = 30.0;
	
	private static final double HUMIDITY_LOW = 40.0;
	private static final double HUMIDITY_HIGH = 70.0;
	
	private static final double LEAF_COLOR_INDEX_LOW = 35.0;
	private static final double LEAF_COLOR_INDEX_HIGH = 55.0;
	
	public static AnalysisResult analyze(PlantHealthRecord record)
	{
		double lmc = record.getLeafMoistureContent();
		double sph = record.getSoilPh();
		double temp = record.getTemperature();
		double hum = record.getHumidity();
		double lci = record.getLeafColorIndex();
		
		String lmc_res = (lmc < LEAF_MOISTURE_CONTENT_LOW) ? "Low" : (lmc > LEAF_MOISTURE_CONTENT_HIGH) ? "High" : "Normal";
		
		String sph_res = (sph < SOIL_PH_LOW) ? "Low" : (sph > SOIL_PH_HIGH) ? "High" : "Normal";
		
		String temp_res = (temp < TEMPERATURE_LOW) ? "Low" : (temp > TEMPERATURE_HIGH) ? "High" : "Normal";
		
		String hum_res = (hum < HUMIDITY_LOW) ? "Low" : (hum > HUMIDITY_HIGH) ? "High" : "Normal";
		
		String lci_res = (lci < LEAF_COLOR_INDEX_LOW) ? "Low" : (lci > LEAF_COLOR_INDEX_HIGH) ? "High" : "Normal";
				
		return new AnalysisResult(lmc_res, sph_res, temp_res, hum_res, lci_res);
	}
	
	public static List<AnalysisResult> analyzeAll(List<PlantHealthRecord> records)
    {
        List<AnalysisResult> results = new ArrayList<>();
        for (PlantHealthRecord r : records)
        {
            results.add(analyze(r));
        }
        return results;
    }
	
	public static class AnalysisResult
	{
		public String res_lmc;
		public String res_sph;
		public String res_temp;
		public String res_hum;
		public String res_lci;
		
		public AnalysisResult(String res_lmc, String res_sph, String res_temp, String res_hum, String res_lci)
		{
			this.res_lmc = res_lmc;
			this.res_sph = res_sph;
			this.res_temp = res_temp;
			this.res_hum = res_hum;
			this.res_lci = res_lci;
		}

		@Override
		public String toString() 
		{
			return String.format("Leaf Moisture Content: %s | Soil pH: %s | Temperature: %s | Humidity: %s  | Leaf Color Index: %s",res_lmc, res_sph, res_temp, res_hum, res_lci);
			//return "AnalysisResult [res_lmc=" + res_lmc + ", res_sph=" + res_sph + ", res_temp=" + res_temp + ", res_hum=" + res_hum + ", res_lci=" + res_lci + "]";
		}
	}
}
