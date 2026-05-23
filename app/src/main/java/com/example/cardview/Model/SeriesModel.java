package com.example.cardview.Model; // Note: Ensure this matches your package name structure

public class SeriesModel {
    int images1; // Holds image resource ID
    String text; // Holds item text label

    public SeriesModel(int images1, String text) {
        this.images1 = images1;
        this.text = text;
    }

    // Getter and Setter
    public int getImages1() {
        return images1;
    }

    public void setImages1(int images1) {
        this.images1 = images1;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}