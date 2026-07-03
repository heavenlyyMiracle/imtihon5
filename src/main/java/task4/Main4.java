package task4;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main4 {
    public static void main(String[] args) throws URISyntaxException, IOException, InterruptedException {

        HttpClient httpClient = HttpClient.newHttpClient();

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(new URI("https://cbu.uz/uz/arkhiv-kursov-valyut/json/"))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());


        JSONArray jsonArray = new JSONArray(response.body());

        for (int i = 0; i < jsonArray.length(); i++) {

            JSONObject jsonObject = jsonArray.getJSONObject(i);

            System.out.println(jsonObject.get("CcyNm_UZC"));
            System.out.println(jsonObject.get("Diff"));
            System.out.println(jsonObject.get("Rate"));
            System.out.println(jsonObject.get("Ccy"));
            System.out.println(jsonObject.get("id"));
            System.out.println(jsonObject.get("Code"));
            System.out.println(jsonObject.get("Nominal"));
            System.out.println(jsonObject.get("Date"));
            System.out.println("---------------");



        }




    }
}
