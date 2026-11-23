package org.example.services;

import org.apache.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;
import tools.jackson.databind.JsonNode;

import java.util.Iterator;
import java.util.Objects;

@Service
public class WikiService {

    private final RestClient restClient;

    public WikiService(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder
                .baseUrl("https://en.wikipedia.org")
                .defaultHeader(
                        HttpHeaders.USER_AGENT,
                        "WikiChallengeApp/1.0 (contact: matej2@gmail.com)"
                )
                .build();
    }

    public String getPageContent(String title) {

        String url = UriComponentsBuilder
                .fromPath("/w/api.php")
                .queryParam("action", "query")
                .queryParam("prop", "extracts")
                .queryParam("titles", title)
                .queryParam("explaintext", 1)
                .queryParam("exsectionformat", "plain")
                .queryParam("format", "json")
                .build()
                .encode()
                .toUriString();

        JsonNode response = restClient.get()
                .uri(url)
                .retrieve()
                .body(JsonNode.class);

        JsonNode pages = Objects.requireNonNull(response)
                .path("query")
                .path("pages");

        Iterator<JsonNode> pageIterator = pages.values().iterator();

        if (!pageIterator.hasNext()) {
            return "";
        }
        return pageIterator.next()
                .path("extract")
                .asString();
    }
}