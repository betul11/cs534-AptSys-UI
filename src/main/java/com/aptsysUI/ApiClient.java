package com.aptsysUI;

import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class ApiClient {
    private static final String BASE_URL = "http://localhost:8080/api/v1/appointments";
    private final HttpClient client;
    private final Gson gson;

    public ApiClient() {
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public String bookAppointment(String patientId, String doctorId, String time, String notes) {
        try {
            // 1. Create the JSON payload
            Map<String, String> data = Map.of(
                    "patientId", patientId,
                    "doctorId", doctorId,
                    "slotTime", time,
                    "notes", notes
            );
            String jsonBody = gson.toJson(data);

            // 2. Build the POST request
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            // 3. Send it
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // 4. Return result
            if (response.statusCode() == 200 || response.statusCode() == 201) {
                return "Success! Appointment Booked.\nServer Response: " + response.body();
            } else {
                return "Error (" + response.statusCode() + "): " + response.body();
            }

        } catch (Exception e) {
            return "Connection Failed: " + e.getMessage();
        }
    }
}