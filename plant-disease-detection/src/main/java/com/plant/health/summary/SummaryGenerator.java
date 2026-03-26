package com.plant.health.summary;

import java.util.ArrayList;
import java.util.List;

import com.plant.health.analysis.ParameterAnalysis;

public class SummaryGenerator 
{
    public static void printSummary(List<ParameterAnalysis.AnalysisResult> results) 
    {
        if (results == null || results.isEmpty()) 
        {
            System.out.println("No analysis results to summarize.");
            return;
        }

        int total = results.size();

        int waterStressCount = 0;
        int nutrientDefCount = 0;
        int fungalRiskCount = 0;
        int pestInfestCount = 0;

        List<Integer> waterStressIdx = new ArrayList<>();
        List<Integer> nutrientDefIdx = new ArrayList<>();
        List<Integer> fungalRiskIdx = new ArrayList<>();
        List<Integer> pestInfestIdx = new ArrayList<>();

        for (int i = 0; i < total; i++)
        {
            ParameterAnalysis.AnalysisResult r = results.get(i);
            int recordNo = i + 1;

            boolean waterStress = isLow(r.res_lmc) && isHigh(r.res_temp);
            boolean nutrientDef = isLow(r.res_sph) && isLow(r.res_lci);
            boolean fungalRisk = isHigh(r.res_hum) && isHigh(r.res_temp);
            boolean pestInfest = isHigh(r.res_lci);

            if (waterStress) 
            {
                waterStressCount++;
                waterStressIdx.add(recordNo);
            }
            
            if (nutrientDef) 
            {
                nutrientDefCount++;
                nutrientDefIdx.add(recordNo);
            }
            
            if (fungalRisk) 
            {
                fungalRiskCount++;
                fungalRiskIdx.add(recordNo);
            }
            
            if (pestInfest)
            {
                pestInfestCount++;
                pestInfestIdx.add(recordNo);
            }
        }

        System.out.printf("Total records analyzed: %d%n", total);
        System.out.println();

        printLine("Water stress / Drought", waterStressCount, total, waterStressIdx, "Pattern: Low moisture + High temperature", "Tip: Consider timely irrigation/mulching; monitor soil moisture.");

        printLine("Nutrient Deficiency (Nitrogen)", nutrientDefCount, total, nutrientDefIdx, "Pattern: Low pH + Low Leaf Color Index", "Tip: Check soil pH; consider liming if acidic and apply N fertilizer as per recommendation.");

        printLine("Fungal Disease Risk", fungalRiskCount, total, fungalRiskIdx, "Pattern: High humidity + High temperature", "Tip: Improve airflow, reduce leaf wetness period; scout and apply fungicide if necessary.");

        printLine("Pest Infestation / Chlorophyll Buildup", pestInfestCount, total, pestInfestIdx, "Pattern: High Leaf Color Index", "Tip: Inspect for pests (mites, aphids etc.); balance nutrition and monitor chlorophyll levels.");

        System.out.println();
    }

    private static boolean isLow(String v) 
    {
        return "Low".equalsIgnoreCase(v);
    }

    private static boolean isHigh(String v) 
    {
        return "High".equalsIgnoreCase(v);
    }

    private static double pct(int count, int total) 
    {
        return total == 0 ? 0.0 : (count * 100.0 / total);
    }

    private static void printLine(String issueName, int count, int total, List<Integer> indices, String patternDesc, String recommendation)
    {
        System.out.printf("%s: %d (%.1f%%)%n", issueName, count, pct(count, total));
        System.out.printf("  %s%n", patternDesc);
        if (count > 0) 
        {
            System.out.printf("  Affected records: %s%n", indices.toString());
            System.out.printf("  Recommendation: %s%n", recommendation);
        } 
        
        else 
        {
            System.out.println("  Affected records: []");
        }
        System.out.println();
    }
}
