package org.example.services;


import com.bitplan.mediawiki.japi.Mediawiki;
import org.springframework.stereotype.Service;

@Service
public class GeosearchService {
    public String searchLocations(String location) throws Exception {
        Mediawiki wiki = new Mediawiki("https://en.wikipedia.org");
        return wiki.getPageContent("Ljubljana");
    }
}
