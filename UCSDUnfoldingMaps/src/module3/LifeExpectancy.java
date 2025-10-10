package module3;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import de.fhpotsdam.unfolding.UnfoldingMap;
import de.fhpotsdam.unfolding.data.Feature;
import de.fhpotsdam.unfolding.data.GeoJSONReader;
import de.fhpotsdam.unfolding.marker.Marker;
import de.fhpotsdam.unfolding.providers.Google;
import de.fhpotsdam.unfolding.utils.MapUtils;
import processing.core.PApplet;

public class LifeExpectancy extends PApplet{
	UnfoldingMap map;
	Map<String,Float> lifeExpByCountry;
//	String csvFile="/UCSDUnfoldingMaps/data/LifeExpectancyWorldBankModule3.csv";
	String lifeExpectancyFile="../data/LifeExpectancyWorldBankModule3.csv";
	String countriesFile="../data/countries.geo.json";
	List<Feature> countries;
	List<Marker> countryMarkers;
	public void setup() {
		size(800,600);
		map=new UnfoldingMap(this, 50, 50, 700, 500, new Google.GoogleMapProvider());
		MapUtils.createDefaultEventDispatcher(this, map);
		lifeExpByCountry = loadLifeExpectancyFromCSV(lifeExpectancyFile);
		
		countries = GeoJSONReader.loadData(this, countriesFile);
		countryMarkers = MapUtils.createSimpleMarkers(countries);
		System.out.println(countryMarkers.size());
	map.addMarkers(countryMarkers);
	shadeCountries();
		
		
	}
	public void draw() {
		map.draw();
	}
	private void shadeCountries() {
		
		for(Marker marker:countryMarkers) {
			String countryId = marker.getId();
			if(lifeExpByCountry.containsKey(countryId)) {
				float lifeExp = lifeExpByCountry.get(countryId);
				int colorLevel = (int) map(lifeExp, 40,90,10,255);
				marker.setColor(color(255-colorLevel,100,colorLevel));
			}else {
				marker.setColor(color(150,150,150));
			}
		}
	}
	private Map<String, Float> loadLifeExpectancyFromCSV(String filePath){
		Map<String,Float> lifeExpMap=new HashMap<String, Float>();
		
		String[] rows = loadStrings(filePath);
		for(int x=0; x<rows.length; x++) {
			String row=rows[x];
			String[] columns = row.split(",");

			if(columns.length==0) break;
			System.out.println(x+"/"+rows.length + " - " + columns[5]);
			if(isFloatParseable(columns[5]))
			 {
				float value = Float.parseFloat(columns[5]);
				lifeExpMap.put(columns[4],value);
			}else {
				lifeExpMap.put(columns[4],0f);
			}
		}
		
		return lifeExpMap;
	}
private boolean isFloatParseable(String value) {
	boolean answer=true;
	try {
		 Float.parseFloat(value);
	}catch (NumberFormatException n) {
		answer=false;
	}
	return answer;
}
}
