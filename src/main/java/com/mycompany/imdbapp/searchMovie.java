/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.imdbapp;

/**
 *
 * @author semih
 */
public class searchMovie {
    private String title = "";
    private String year = "";
    private String imdbID = "";
    private String type = "";
    private String img = "";

    public searchMovie() {
    }
    
    public searchMovie(String title, String year, String imdbID, String type, String img) {
        this.title = title;
        this.year = year;
        this.imdbID = imdbID;
        this.type = type;
        this.img = img;
    }
    
    public String getTitle() {
        return title;
    }

    public String getYear() {
        return year;
    }

    public String getImdbID() {
        return imdbID;
    }

    public String getType() {
        return type;
    }

    public String getImg() {
        return img;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public void setImdbID(String imdbID) {
        this.imdbID = imdbID;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setImg(String img) {
        this.img = img;
    }
    
    
}
