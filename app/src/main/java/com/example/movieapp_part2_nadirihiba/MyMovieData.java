package com.example.movieapp_part2_nadirihiba;

public  class MyMovieData  {

    private String movieName;
    private String movieDate;
    private String movieImage;
    private String movieDescription;
    private int movieId;

    public MyMovieData(int id, String title, String releaseDate, String imageUrl) {
        this.movieId=id;
        this.movieName=title;
        this.movieDate=releaseDate;
        this.movieImage=imageUrl;
    }


    public int getMovieId() {
        return movieId;
    }
    public String getMovieName() {
        return movieName;
    }
    public String getMovieDate() {
        return movieDate;
    }
    public String getMovieImage() {
        return movieImage;
    }
    public String getMovieDescription() {
        return movieDescription;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public void setMovieDate(String movieDate) {
        this.movieDate = movieDate;
    }

    public void setMovieImage(String movieImage) {
        this.movieImage = movieImage;
    }

    public void setMovieDescription(String movieDescription) {
        this.movieDescription = movieDescription;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }


}

