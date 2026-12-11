package ArrayDemoNew.CollectionFramework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ComparableDemo implements Comparable<ComparableDemo>  {
    private int year;
    private String movieName;

    ComparableDemo(int year, String movieName){
        this.year=year;
        this.movieName=movieName;
    }

    public int getYear(){
        return year;
    }
    public String getMovieName(){
        return movieName;
    }

    public int compareTo(ComparableDemo m){
        return this.year - m.year;
    }

    @Override
    public String toString() {
        return "ComparableDemo{" +
                "year=" + year +
                ", movieName='" + movieName + '\'' +
                '}';
    }
}

class Main{
    public static void main(String[] args) {
        ArrayList<ComparableDemo> arrayList= new ArrayList<>();
        arrayList.add(new ComparableDemo(2001,"Tere Naam"));
        arrayList.add(new ComparableDemo(2005,"Kaho na kaho"));
        arrayList.add(new ComparableDemo(2000,"Koi mil gaya"));
        arrayList.add(new ComparableDemo(1999,"Sheru"));

        Collections.sort(arrayList);

        System.out.println(arrayList);


    }
}