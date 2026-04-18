# NYC Taxi Hotspot Detection — Apache Spark, Scala & Getis-Ord Statistics

## Overview
Built a distributed hotspot detection system on NYC Yellow Taxi trip data using Apache Spark and Scala. Applied the **Getis-Ord G* statistic** — a statistical method used in spatial data mining and GIS — to identify statistically significant geographic hotspots and cold spots in taxi pickup/dropoff activity across NYC grid cells.

## Skills Demonstrated
- **Apache Spark** — distributed computation, RDD/DataFrame operations at scale
- **Scala** — object-oriented + functional Spark application development
- **Spatial Data Mining** — Getis-Ord G* statistic for hotspot detection
- **Statistical Analysis** — Z-score computation, neighborhood weighting, significance testing
- **Big Data Processing** — NYC taxi dataset (millions of records) processed in parallel
- **GIS / Geospatial Analysis** — grid-cell spatial indexing, neighbor identification

## Tech Stack
`Apache Spark` · `Scala` · `Spatial Statistics` · `Getis-Ord G*` · `NYC Taxi Dataset`

## What Was Built

### Hot Zone Analysis
- Identifies rectangular zones with the highest concentration of taxi trips
- Uses spatial joins to count trip density per zone

### Hot Cell Analysis (Getis-Ord G*)
The statistical core of the project:
1. Divides NYC into a 3D grid (longitude × latitude × time)
2. For each cell, computes the **Getis-Ord G* z-score** by:
   - Summing trip counts in all 26 neighboring cells
   - Normalizing against global mean and standard deviation
   - Identifying cells with statistically significant clustering (high z-score = hotspot)
3. Returns top hotspot cells ranked by z-score

## How to Run
```bash
# Build and submit to Spark
spark-submit --class cse511.Main CSE511-Hotspot-Analysis-assembly-0.1.0.jar \
  hotzoneanalysis <input_path> <zone_file> \
  hotcellanalysis <input_path>
```

## Files
| File | Description |
|------|-------------|
| `Main.scala` | Entry point — routes to hot zone or hot cell analysis |
| `HotcellAnalysis.scala` | Getis-Ord G* hotspot detection logic |
| `HotcellUtils.scala` | Utility functions for grid indexing and neighbor computation |
| `HotzoneUtils.scala` | Zone-based density aggregation utilities |
| `report.pdf` | Full report with hotspot maps and statistical results |
