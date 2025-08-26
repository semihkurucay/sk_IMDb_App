/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.imdbapp;

import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.exceptions.UnirestException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author semih
 */
public class apiProcess {

    private final String apiKey = "https://collectapi.com/tr/ <api_key>";
    private JSONArray array;
    private JSONObject object;

    public ArrayList<searchMovie> list(String name) {
        ArrayList<searchMovie> getList = new ArrayList<>();

        try {
            HttpResponse<String> response = Unirest.get("https://api.collectapi.com/imdb/imdbSearchByName?query=" + name)
                    .header("content-type", "application/json")
                    .header("authorization", "apikey 3DffkkZwB2G9SFtHnG10Mt:2T8D7itebXm4lgDJKuFCEi")
                    .asString();

            if (response.getStatus() == 200) {
                object = new JSONObject(response.getBody());

                array = object.getJSONArray("result");
                for (int i = 0; i < array.length(); i++) {
                    object = array.getJSONObject(i);
                    getList.add(new searchMovie(object.getString("Title"), object.getString("Year"), object.getString("imdbID"), object.getString("Type"), object.getString("Poster")));
                }
            }else{
                JOptionPane.showMessageDialog(null, "Api erişim hatası.\nCode : " + response.getStatus(), "Api Erişim", JOptionPane.WARNING_MESSAGE);
            }
            
        } catch (UnirestException e) {
            JOptionPane.showMessageDialog(null, "Arama yapılırken api bağlantısında sıkıntı olduğu için devam edilemiyor.\nErrorCode : " + e.getMessage(), "HATA - api.getLanguage()", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Arama yapılırken api bağlantısında sıkıntı olduğu için devam edilemiyor.\nErrorCode : " + e.getMessage(), "HATA - api.getLanguage()", JOptionPane.ERROR_MESSAGE);
        }

        return getList;
    }

    public movie movieInfo(String imdbID) {
        movie getMovie = new movie();

        try {
            HttpResponse<String> response = Unirest.get("https://api.collectapi.com/imdb/imdbSearchById?movieId="+ imdbID)
                    .header("content-type", "application/json")
                    .header("authorization", apiKey)
                    .asString();
            
            if(response.getStatus() == 200){
                object = new JSONObject(response.getBody()).getJSONObject("result");
                getMovie = new movie(object.getString("Title"),object.getString("Year"), object.getString("Released"), object.getString("Runtime"), object.getString("Genre"), object.getString("Director"), object.getString("Writer"), object.getString("Actors"), object.getString("Plot"), object.getString("Language"), object.getString("Country"), object.getString("Poster"), object.getString("imdbRating"), object.getString("imdbVotes"), object.getString("imdbID"), object.getString("BoxOffice"), object.getString("Production"));
            }else{
                JOptionPane.showMessageDialog(null, "Api erişim hatası.\nCode : " + response.getStatus(), "Api Erişim", JOptionPane.WARNING_MESSAGE);
            }
            
        } catch (UnirestException e) {
            JOptionPane.showMessageDialog(null, "Bilgiler getirilirken api bağlantısında sıkıntı olduğu için devam edilemiyor.\nErrorCode : " + e.getMessage(), "HATA - api.getLanguage()", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Bilgiler getirilirken api bağlantısında sıkıntı olduğu için devam edilemiyor.\nErrorCode : " + e.getMessage(), "HATA - api.getLanguage()", JOptionPane.ERROR_MESSAGE);
        }

        return getMovie;
    }
}
