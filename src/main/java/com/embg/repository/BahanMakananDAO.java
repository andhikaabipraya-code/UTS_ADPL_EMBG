package com.embg.repository;

import com.embg.model.BahanMakanan;
import com.embg.model.NilaiGizi;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class BahanMakananDAO implements IBahanMakananRepository {

    private static final String BASE_URL = "http://localhost:8080/api/bahan";
    private final HttpClient httpClient = HttpClient.newHttpClient();

    @Override
    public List<BahanMakanan> getAllBahan() {
        List<BahanMakanan> list = new ArrayList<>();

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                JsonArray jsonArray = JsonParser.parseString(response.body()).getAsJsonArray();

                for (JsonElement element : jsonArray) {
                    JsonObject obj = element.getAsJsonObject();

                    NilaiGizi gizi = new NilaiGizi(
                            obj.get("kalori").getAsInt(),
                            obj.get("protein").getAsInt(),
                            obj.get("karbohidrat").getAsInt(),
                            obj.get("lemak").getAsInt()
                    );

                    BahanMakanan bahan = new BahanMakanan(
                            obj.get("id").getAsInt(),
                            obj.get("namaProduk").getAsString(),
                            obj.get("harga").getAsInt(),
                            obj.get("jumlah").getAsInt(),
                            obj.get("satuan").getAsString(),
                            gizi
                    );

                    list.add(bahan);
                }
            } else {
                System.err.println("Gagal mengambil data. Status code: " + response.statusCode());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean updateStok(int id, int jumlahBaru) {
        try {
            String jsonBody = "{\"jumlah\":" + jumlahBaru + "}";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/" + id))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            return response.statusCode() == 200;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean tambahBahan(BahanMakanan bahan) {
        try {
            JsonObject obj = new JsonObject();
            obj.addProperty("namaProduk", bahan.getNamaProduk());
            obj.addProperty("harga", bahan.getHarga());
            obj.addProperty("jumlah", bahan.getJumlah());
            obj.addProperty("satuan", bahan.getSatuan());
            obj.addProperty("kalori", bahan.getInfoGizi().getKalori());
            obj.addProperty("protein", bahan.getInfoGizi().getProtein());
            obj.addProperty("karbohidrat", bahan.getInfoGizi().getKarbohidrat());
            obj.addProperty("lemak", bahan.getInfoGizi().getLemak());

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(obj.toString()))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            return response.statusCode() == 201 || response.statusCode() == 200;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean hapusBahan(int id) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/" + id))
                    .DELETE()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            return response.statusCode() == 204 || response.statusCode() == 200;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
