import java.util.Scanner;
import java.io.File;
import java.io.IOException;
public class ReadFiles{
    public static void readFiles(){
        try{
            //artist_name;track_name;release_date;genre;len;shake the audience;obscene;danceability;loudness;topic
            /*Total number of songs
            Total number of songs from 1982, 2000, 2015 (each separate reports)
            How many songs have danceability ratings > 0.80
            Song with largest len
            Song with lowest shakeability score
            Loudest song (song with the highest loudness rating)
            Average obscenity level in each decade (1950-1959, 1960-1969, etc.)
            How many songs have Michael Jackson in it? How many have Whitney Houston in it? */
            
            Scanner in = new Scanner(new File("songs 2025-2026 ANSI.csv"));
            Song[] songs = new Song[283711];
            int count = 0;
            int songs1982 = 0;
            int songs2000 = 0;
            int songs2015 = 0;
            int danceabilitycount = 0;
            int largestlen = 0;
            int indexlen = 0;
            double lowestshake = 1;
            int shakeindex = 0;
            double mostloud = 0;
            int loudindex = 0;
            double obscene1950s = 0;
            int num1950s = 0;
            double obscene1960s = 0;
            int num1960s = 0;
            double obscene1970s = 0;
            int num1970s = 0;
            double obscene1980s = 0;
            int num1980s = 0;
            double obscene1990s = 0;
            int num1990s = 0;
            double obscene2000s = 0;
            int num2000s = 0;
            double obscene2010s = 0;
            int num2010s = 0;

            while (in.hasNextLine()){
                String line = in.nextLine();
                String artist = line.split(";")[0];
                String title = line.split(";")[1];
                int year = Integer.parseInt(line.split(";")[2]);
                String genre = line.split(";")[3];
                int length = Integer.parseInt(line.split(";")[4]);
                double shaketheaudience = Double.parseDouble(line.split(";")[5]);
                double obscene = Double.parseDouble(line.split(";")[6]);
                double danceability = Double.parseDouble(line.split(";")[7]);
                double loudness = Double.parseDouble(line.split(";")[8]);
                String topic = line.split(";")[9];

                if (year >= 1950 && year <=1959){
                    num1950s ++;
                    obscene1950s += obscene;
                }
                if (year >= 1960 && year <=1969){
                    num1960s ++;
                    obscene1960s += obscene;
                }
                if (year >= 1970 && year <=1979){
                    num1970s ++;
                    obscene1970s += obscene;
                }
                if (year >= 1980 && year <=1989){
                    num1980s ++;
                    obscene1980s += obscene;
                }
                if (year >= 1990 && year <=1999){
                    num1990s ++;
                    obscene1990s += obscene;
                }
                if (year >= 2000 && year <=2009){
                    num2000s ++;
                    obscene2000s += obscene;
                }
                if (year >= 2010 && year <=2019){
                    num2010s ++;
                    obscene2010s += obscene;
                }

                if(loudness > mostloud){
                    mostloud = loudness;
                    loudindex = count;
                }

                if (shaketheaudience < lowestshake){
                    lowestshake = shaketheaudience;
                    shakeindex = count;
                }

                if (largestlen < length){
                    largestlen = length;
                    indexlen = count;
                }

                if(danceability>0.8){
                    danceabilitycount++;
                }
                if(year == 1982){
                    songs1982++;
                }
                if(year == 2000){
                    songs2000++;
                }
                if(year == 2015){
                    songs2015++;
                }

                songs[count] = new Song(artist,title,year,genre,length,shaketheaudience,obscene,danceability,loudness,topic);
                count++;
            }
            in.close();

            System.out.println("there are " + count+1 + " songs");
            System.out.println(songs1982 + " songs released in 1982, " + songs2000 + " songs released in 2000, " + songs2015 + " songs released in 2015.");
            System.out.println("danceability over 0.8 are " + danceabilitycount + " songs");
            System.out.println("largest length = " + songs[indexlen].getTitle());
            System.out.println("lowest shakeability = " + songs[shakeindex].getTitle());
            System.out.println("loudest song = " + songs[loudindex].getTitle());
            System.out.println("average obscenity in 1950s = " + obscene1950s/num1950s);
            System.out.println("average obscenity in 1960s = " + obscene1960s/num1960s);
            System.out.println("average obscenity in 1970s = " + obscene1970s/num1970s);
            System.out.println("average obscenity in 1980s = " + obscene1980s/num1980s);
            System.out.println("average obscenity in 1990s = " + obscene1990s/num1990s);
            System.out.println("average obscenity in 2000s = " + obscene2000s/num2000s);
            System.out.println("average obscenity in 2010s = " + obscene2010s/num2010s);
        }
        catch(IOException e){
            System.out.println("io exception");
            return;
        }
    }
}

