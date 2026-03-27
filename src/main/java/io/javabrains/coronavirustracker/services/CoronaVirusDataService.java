package io.javabrains.coronavirustracker.services;

import io.javabrains.coronavirustracker.models.LocationStats;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.io.StringReader;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class CoronaVirusDataService {

    private static String VIRUS_DATA_URL = "https://raw.githubusercontent.com/CSSEGISandData/COVID-19/master/csse_covid_19_data/csse_covid_19_time_series/time_series_covid19_confirmed_global.csv";

    private static final Map<String, String> COUNTRY_CODE_MAP = new HashMap<>();

    static {
        for (String iso : Locale.getISOCountries()) {
            Locale l = new Locale("", iso);
            COUNTRY_CODE_MAP.put(l.getDisplayCountry(Locale.ENGLISH).toLowerCase(), iso.toLowerCase());
        }
        COUNTRY_CODE_MAP.put("us", "us");
        COUNTRY_CODE_MAP.put("korea, south", "kr");
        COUNTRY_CODE_MAP.put("taiwan*", "tw");
        COUNTRY_CODE_MAP.put("united kingdom", "gb");
        COUNTRY_CODE_MAP.put("russia", "ru");
        COUNTRY_CODE_MAP.put("iran", "ir");
        COUNTRY_CODE_MAP.put("bolivia", "bo");
        COUNTRY_CODE_MAP.put("venezuela", "ve");
        COUNTRY_CODE_MAP.put("vietnam", "vn");
        COUNTRY_CODE_MAP.put("syria", "sy");
        COUNTRY_CODE_MAP.put("tanzania", "tz");
        COUNTRY_CODE_MAP.put("moldova", "md");
        COUNTRY_CODE_MAP.put("brunei", "bn");
        COUNTRY_CODE_MAP.put("cape verde", "cv");
        COUNTRY_CODE_MAP.put("congo (kinshasa)", "cd");
        COUNTRY_CODE_MAP.put("congo (brazzaville)", "cg");
        COUNTRY_CODE_MAP.put("cote d'ivoire", "ci");
        COUNTRY_CODE_MAP.put("diamond princess", "");
        COUNTRY_CODE_MAP.put("ms zaandam", "");
        COUNTRY_CODE_MAP.put("kosovo", "xk"); 
        COUNTRY_CODE_MAP.put("holy see", "va");
        COUNTRY_CODE_MAP.put("laos", "la");
        COUNTRY_CODE_MAP.put("burma", "mm");
        COUNTRY_CODE_MAP.put("czechia", "cz");
        COUNTRY_CODE_MAP.put("micronesia", "fm");
    }

    private String getFlagUrlForCountry(String country) {
        String iso = COUNTRY_CODE_MAP.get(country.toLowerCase());
        if (iso != null && !iso.isEmpty()) {
            return "https://flagcdn.com/w40/" + iso + ".png";
        }
        return "";
    }

    private List<LocationStats> allStats = new ArrayList<>();

    public List<LocationStats> getAllStats() {
        return allStats;
    }

    @PostConstruct
    @Scheduled(cron = "* * 1 * * *")
    public void fetchVirusData() throws IOException, InterruptedException {
        List<LocationStats> newStats = new ArrayList<>();
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(VIRUS_DATA_URL))
                .build();
        HttpResponse<String> httpResponse = client.send(request, HttpResponse.BodyHandlers.ofString());
        StringReader csvBodyReader = new StringReader(httpResponse.body());
        Iterable<CSVRecord> records = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(csvBodyReader);
        for (CSVRecord record : records) {
            LocationStats locationStat = new LocationStats();
            locationStat.setState(record.get("Province/State"));
            String country = record.get("Country/Region");
            locationStat.setCountry(country);
            locationStat.setFlagUrl(getFlagUrlForCountry(country));
            int latestCases = Integer.parseInt(record.get(record.size() - 1));
            int prevDayCases = Integer.parseInt(record.get(record.size() - 2));
            locationStat.setLatestTotalCases(latestCases);
            locationStat.setDiffFromPrevDay(latestCases - prevDayCases);
            newStats.add(locationStat);
        }
        this.allStats = newStats;
    }

}
