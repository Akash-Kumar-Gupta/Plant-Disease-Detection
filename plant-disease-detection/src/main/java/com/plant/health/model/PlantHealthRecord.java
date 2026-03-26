package com.plant.health.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class PlantHealthRecord 
{
	private String plantId;
	private LocalDateTime timeStamp;
	private double leafMoistureContent;
	private double soilPh;
	private double temperature;
	private double humidity;
	private double leafColorIndex;
	
	public static final String[] CSV_HEADERS = 
		{
			"plantId",
			"timeStamp",
			"leafMoistureContent",
			"soilPh",
			"temperature",
			"humidity",
			"leafColorIndex"
	    };
	
	public PlantHealthRecord(String plantId, LocalDateTime timeStamp, double leafMoistureContent, double soilPh, double temperature, double humidity, double leafColorIndex)
	{
		this.plantId = plantId;
		this.timeStamp = timeStamp != null ? timeStamp : LocalDateTime.now();
		this.leafMoistureContent = leafMoistureContent;
		this.soilPh = soilPh;
		this.temperature = temperature;
		this.humidity = humidity;
		this.leafColorIndex = leafColorIndex;
	}
	
	public String[] toCsvRow()
	{
		DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
		return new String[]
				{
						String.valueOf(plantId),
						timeStamp.format(fmt),
						String.valueOf(leafMoistureContent),
						String.valueOf(soilPh),
						String.valueOf(temperature),
						String.valueOf(humidity),
						String.valueOf(leafColorIndex)
				};
	}
	
	
	public String getPlantId() 
	{
		return plantId;
	}

	public LocalDateTime getTimeStamp() 
	{
		return timeStamp;
	}

	public double getLeafMoistureContent()
	{
		return leafMoistureContent;
	}

	public double getSoilPh() 
	{
		return soilPh;
	}

	public double getTemperature()
	{
		return temperature;
	}

	public double getHumidity()
	{
		return humidity;
	}

	public double getLeafColorIndex() 
	{
		return leafColorIndex;
	}

	@Override
	public int hashCode() 
	{
		return Objects.hash(plantId, timeStamp, leafMoistureContent + soilPh + temperature + humidity + leafColorIndex);
	}

	@Override
	public boolean equals(Object o) 
	{
		if(this == o) 
			return true;
		if (!(o instanceof PlantHealthRecord that))
			return false;

        return  Objects.equals(timeStamp, that.timeStamp) &&
                Objects.equals(plantId, that.plantId) &&
        		Double.compare(that.leafMoistureContent, leafMoistureContent) == 0 &&
                Double.compare(that.soilPh, soilPh) == 0 &&
                Double.compare(that.temperature, temperature) == 0 &&
                Double.compare(that.humidity, humidity) == 0 &&
                Double.compare(that.leafColorIndex, leafColorIndex) == 0;
	}

	@Override
	public String toString() 
	{
		return "PlantHealthRecord{" + "timeStamp=" + timeStamp + ", plantId=" + plantId + 
				", leafMoistureContent=" + leafMoistureContent + ", soilPh=" + soilPh + 
				", temperature=" + temperature + ", humidity=" + humidity + ", leafColorIndex=" 
				+ leafColorIndex + '}';
	}
	
	
}
