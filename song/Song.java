public class Song {
    private String title,artist,genre, topic;
    private int year, length;
    private double danceability, loudness, obscene, shaketheaudience;
    
     //artist_name;track_name;release_date;genre;len;shake the audience;obscene;danceability;loudness;topic
    public Song(String artist, String title, int year, String genre, int length, double shaketheaudience, double obscene, double danceability, double loudness, String topic){
        this.title = title;
        this.artist = artist;
        this.genre = genre;
        this.year = year;
        this.danceability = danceability;
        this.length = length;
        this.shaketheaudience = shaketheaudience;
        this.obscene = obscene;
        this.loudness = loudness;
        this.topic = topic;

    }

    public String getTitle(){
        return title;
    }
    public String getArtist(){
        return artist;
    }
    public String getGenre(){
        return genre;
    }
    public String getTopic(){
        return topic;
    }
    public int getYear(){
        return year;
    }
    public int getLength(){
        return length;
    }
    public double getDanceability(){
        return danceability;
    }
    public double getShaketheaudience(){
        return shaketheaudience;
    }
    public double getobscene(){
        return obscene;
    }
    public double getLoudness(){
        return loudness;
    }

}
