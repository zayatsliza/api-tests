package services;

import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Map;

public class PayloadBuilder {
    private String URL;

    protected String id;
    protected String recordName;
    protected String location;
    protected ArrayList<Map<String, String>> songs;
    protected String country;
    protected String[] regions;

    public PayloadBuilder(String URL) {
        this.URL = URL;
    }

    public PayloadBuilder withId(String id) {
        this.id = id;
        return this;
    }

    public PayloadBuilder withRecordName(String recordName) {
        this.recordName = recordName;
        return this;
    }

    public PayloadBuilder withLocation(String location) {
        this.location = location;
        return this;
    }

    public PayloadBuilder withSongs(ArrayList<Map<String, String>> songs) {
        this.songs = songs;
        return this;
    }

    public PayloadBuilder withCountry(String country) {
        this.country = country;
        return this;
    }

    public PayloadBuilder withRegions(String[] regions) {
        this.regions = regions;
        return this;
    }

    public Integer build() {
        PostPayloadReq req = new PostPayloadReq(URL);
        HttpResponse<String> response = req.createObject(this);
        return response.statusCode();
    }
}
